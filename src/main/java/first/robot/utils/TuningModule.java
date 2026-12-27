// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot.utils;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.DoubleSupplier;

import org.wpilib.driverstation.RobotState;
import org.wpilib.math.controller.ArmFeedforward;
import org.wpilib.math.controller.ElevatorFeedforward;
import org.wpilib.math.controller.PIDController;
import org.wpilib.math.controller.SimpleMotorFeedforward;
import org.wpilib.networktables.NetworkTable;
import org.wpilib.networktables.NetworkTableEntry;
import org.wpilib.networktables.NetworkTableEvent;
import org.wpilib.networktables.NetworkTableInstance;
import org.wpilib.networktables.NetworkTableListener;


public class TuningModule {
  private static NetworkTableInstance m_tableInstance = NetworkTableInstance.getDefault();
  private static NetworkTable m_table = m_tableInstance.getTable("Tuning");
  private static ArrayList<NetworkTableListener> m_listeners = new ArrayList<NetworkTableListener>();
  
  private static void addListener(NetworkTableEntry entry, DoubleConsumer setter, DoubleSupplier getter) {
    entry.setDefaultDouble(getter.getAsDouble());
    Consumer<NetworkTableEvent> callback = (NetworkTableEvent event) -> { 
      setter.accept(entry.getDouble(getter.getAsDouble()));
      System.out.println("Callback executed");
    };
    m_listeners.add(NetworkTableListener.createListener(entry, EnumSet.of(NetworkTableEvent.Kind.VALUE_ALL), callback));
  }

  private static void checkForFMS() {
    if (RobotState.isFMSAttached()) {
      System.out.println("Tuning module used with FMS attached, you may have forgotten to remove testing code.");
    }
  }

  public static void addPID(String name, PIDController pidController) {
    checkForFMS();

    addListener(m_table.getEntry("pid/" + name + "/kP"), pidController::setP, pidController::getP);
    addListener(m_table.getEntry("pid/" + name + "/kI"), pidController::setI, pidController::getI);
    addListener(m_table.getEntry("pid/" + name + "/kD"), pidController::setD, pidController::getD);
  }


  public static void addFeedforward(String name, SimpleMotorFeedforward feedforward) {
    checkForFMS();

    addListener(m_table.getEntry("feedforward/" + name + "/kS"), feedforward::setKs, feedforward::getKs);
    addListener(m_table.getEntry("feedforward/" + name + "/kV"), feedforward::setKv, feedforward::getKv);
    addListener(m_table.getEntry("feedforward/" + name + "/kA"), feedforward::setKa, feedforward::getKa);
  }


  public static void addFeedforward(String name, ArmFeedforward feedforward) {
    checkForFMS();
    
    addListener(m_table.getEntry("feedforward/" + name + "/kS"), feedforward::setKs, feedforward::getKs);
    addListener(m_table.getEntry("feedforward/" + name + "/kG"), feedforward::setKg, feedforward::getKg);
    addListener(m_table.getEntry("feedforward/" + name + "/kV"), feedforward::setKv, feedforward::getKv);
    addListener(m_table.getEntry("feedforward/" + name + "/kA"), feedforward::setKa, feedforward::getKa);
  }


  public static void addFeedforward(String name, ElevatorFeedforward feedforward) {
    checkForFMS();

    addListener(m_table.getEntry("feedforward/" + name + "/kS"), feedforward::setKs, feedforward::getKs);
    addListener(m_table.getEntry("feedforward/" + name + "/kG"), feedforward::setKg, feedforward::getKg);
    addListener(m_table.getEntry("feedforward/" + name + "/kV"), feedforward::setKv, feedforward::getKv);
    addListener(m_table.getEntry("feedforward/" + name + "/kA"), feedforward::setKa, feedforward::getKa);
  } 
}