// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot.utils;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.DoubleSupplier;

import org.wpilib.command2.Commands;
import org.wpilib.command2.button.Trigger;
import org.wpilib.driverstation.RobotState;
import org.wpilib.math.controller.ArmFeedforward;
import org.wpilib.math.controller.ElevatorFeedforward;
import org.wpilib.math.controller.PIDController;
import org.wpilib.math.controller.SimpleMotorFeedforward;
import org.wpilib.networktables.DoubleEntry;
import org.wpilib.networktables.NetworkTable;
import org.wpilib.networktables.NetworkTableEvent;
import org.wpilib.networktables.NetworkTableInstance;
import org.wpilib.networktables.NetworkTableListener;
import org.wpilib.units.measure.AngularVelocity;

import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.configs.SlotConfigs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;


public class TuningModule {
  private static NetworkTableInstance m_tableInstance = NetworkTableInstance.getDefault();
  private static NetworkTable m_table = m_tableInstance.getTable("Tuning");
  private static ArrayList<DoubleEntry> m_entries = new ArrayList<DoubleEntry>();
  private static ArrayList<NetworkTableListener> m_listeners = new ArrayList<NetworkTableListener>();
  private static ArrayList<TalonFXTunable> m_talonFXTunables = new ArrayList<TalonFXTunable>();
  
  private static void addListener(DoubleEntry entry, DoubleConsumer setter, DoubleSupplier getter) {
    entry.setDefault(getter.getAsDouble());
    Consumer<NetworkTableEvent> callback = (NetworkTableEvent event) -> { 
      setter.accept(entry.get(getter.getAsDouble()));
    };

    m_entries.add(entry);
    m_listeners.add(NetworkTableListener.createListener(entry, EnumSet.of(NetworkTableEvent.Kind.VALUE_ALL), callback));
  }

  private static void checkForFMS() {
    if (RobotState.isFMSAttached()) {
      System.out.println("Tuning module used with FMS attached, you may have forgotten to remove testing code.");
    }
  }

  public static void addPID(String name, PIDController pidController) {
    checkForFMS();

    addListener(m_table.getDoubleTopic("pid/" + name + "/kP").getEntry(pidController.getP()), pidController::setP, pidController::getP);
    addListener(m_table.getDoubleTopic("pid/" + name + "/kI").getEntry(pidController.getI()), pidController::setI, pidController::getI);
    addListener(m_table.getDoubleTopic("pid/" + name + "/kD").getEntry(pidController.getD()), pidController::setD, pidController::getD);
  }


  public static void addFeedforward(String name, SimpleMotorFeedforward feedforward) {
    checkForFMS();

    addListener(m_table.getDoubleTopic("feedforward/" + name + "/kS").getEntry(feedforward.getKs()), feedforward::setKs, feedforward::getKs);
    addListener(m_table.getDoubleTopic("feedforward/" + name + "/kV").getEntry(feedforward.getKv()), feedforward::setKv, feedforward::getKv);
    addListener(m_table.getDoubleTopic("feedforward/" + name + "/kA").getEntry(feedforward.getKa()), feedforward::setKa, feedforward::getKa);
  }


  public static void addFeedforward(String name, ArmFeedforward feedforward) {
    checkForFMS();
    
    addListener(m_table.getDoubleTopic("feedforward/" + name + "/kS").getEntry(feedforward.getKs()), feedforward::setKs, feedforward::getKs);
    addListener(m_table.getDoubleTopic("feedforward/" + name + "/kG").getEntry(feedforward.getKg()), feedforward::setKg, feedforward::getKg);
    addListener(m_table.getDoubleTopic("feedforward/" + name + "/kV").getEntry(feedforward.getKv()), feedforward::setKv, feedforward::getKv);
    addListener(m_table.getDoubleTopic("feedforward/" + name + "/kA").getEntry(feedforward.getKa()), feedforward::setKa, feedforward::getKa);
  }


  public static void addFeedforward(String name, ElevatorFeedforward feedforward) {
    checkForFMS();

    addListener(m_table.getDoubleTopic("feedforward/" + name + "/kS").getEntry(feedforward.getKs()), feedforward::setKs, feedforward::getKs);
    addListener(m_table.getDoubleTopic("feedforward/" + name + "/kG").getEntry(feedforward.getKg()), feedforward::setKg, feedforward::getKg);
    addListener(m_table.getDoubleTopic("feedforward/" + name + "/kV").getEntry(feedforward.getKv()), feedforward::setKv, feedforward::getKv);
    addListener(m_table.getDoubleTopic("feedforward/" + name + "/kA").getEntry(feedforward.getKa()), feedforward::setKa, feedforward::getKa);
  }

  public static void addTalonFX(String name, TalonFX talon, int slotNumber) {
    checkForFMS();

    m_talonFXTunables.add(new TalonFXTunable(name, talon, slotNumber));
  }

  private static class TalonFXTunable {
    private SlotConfigs m_slotConfigs;
    private StatusSignal<AngularVelocity> m_velocity;

    private Trigger m_trigger;
    private volatile boolean m_changeQueued = false;

    public TalonFXTunable(String name, TalonFX talon, int slotNumber) {
      TalonFXConfiguration configs = new TalonFXConfiguration();
      talon.getConfigurator().refresh(configs);
      m_velocity = talon.getVelocity();

      switch (slotNumber) {
        case 0 -> m_slotConfigs = SlotConfigs.from(configs.Slot0);
        case 1 -> m_slotConfigs = SlotConfigs.from(configs.Slot1);
        case 2 -> m_slotConfigs = SlotConfigs.from(configs.Slot2);
        default -> {
          m_slotConfigs = SlotConfigs.from(configs.Slot0);
          System.out.println("Invalid tuning slot for a TalonFX was provided to TuningModule, defaulting to Slot0");
        }
      }

      addTalonListener(m_table.getDoubleTopic("talonFX/pid/" + name + "/kP").getEntry(m_slotConfigs.kP), (double value) -> m_slotConfigs.kP = value, m_slotConfigs.kP);
      addTalonListener(m_table.getDoubleTopic("talonFX/pid/" + name + "/kI").getEntry(m_slotConfigs.kI), (double value) -> m_slotConfigs.kI = value, m_slotConfigs.kI);
      addTalonListener(m_table.getDoubleTopic("talonFX/pid/" + name + "/kD").getEntry(m_slotConfigs.kD), (double value) -> m_slotConfigs.kD = value, m_slotConfigs.kD);
      addTalonListener(m_table.getDoubleTopic("talonFX/feedforward/" + name + "/kS").getEntry(m_slotConfigs.kS), (double value) -> m_slotConfigs.kS = value, m_slotConfigs.kS);
      addTalonListener(m_table.getDoubleTopic("talonFX/feedforward/" + name + "/kG").getEntry(m_slotConfigs.kG), (double value) -> m_slotConfigs.kG = value, m_slotConfigs.kG);
      addTalonListener(m_table.getDoubleTopic("talonFX/feedforward/" + name + "/kV").getEntry(m_slotConfigs.kV), (double value) -> m_slotConfigs.kV = value, m_slotConfigs.kV);
      addTalonListener(m_table.getDoubleTopic("talonFX/feedforward/" + name + "/kA").getEntry(m_slotConfigs.kA), (double value) -> m_slotConfigs.kA = value, m_slotConfigs.kA);
      
      BooleanSupplier supplier = () -> {
        return m_changeQueued && Math.abs(m_velocity.refresh().getValueAsDouble()) < 0.05;
      };
      m_trigger = new Trigger(supplier);
      m_trigger.onTrue(
        Commands.runOnce(() -> {
          SlotConfigs configsToApply;
          synchronized (this ) {
            configsToApply = m_slotConfigs.clone();
            m_changeQueued = false;
          }
          talon.getConfigurator().apply(configsToApply);
        }).ignoringDisable(true)
      );
    }

    private void addTalonListener(DoubleEntry entry, DoubleConsumer setter, double defaultValue) {
      entry.setDefault(defaultValue);

      Consumer<NetworkTableEvent> callback = (NetworkTableEvent event) -> {
        synchronized (this) {
          setter.accept(entry.get(defaultValue));
          m_changeQueued = true;
        }
      };

      m_entries.add(entry);
      m_listeners.add(NetworkTableListener.createListener(entry, EnumSet.of(NetworkTableEvent.Kind.VALUE_ALL), callback));
    }
  }
}