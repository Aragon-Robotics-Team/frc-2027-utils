// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot.utils;

import java.util.function.BooleanSupplier;
import java.util.function.DoubleSupplier;
import java.util.function.IntSupplier;
import java.util.function.LongSupplier;

import org.littletonrobotics.junction.Logger;
import org.littletonrobotics.junction.mechanism.LoggedMechanism2d;
import org.wpilib.units.Measure;
import org.wpilib.units.Unit;
import org.wpilib.util.WPISerializable;
import org.wpilib.util.protobuf.Protobuf;
import org.wpilib.util.struct.Struct;
import org.wpilib.util.struct.StructSerializable;

import us.hebi.quickbuf.ProtoMessage;

public class ConfigurableLogger {
  private static boolean areElectricalValuesLogged = true;
  private static boolean areDashboardValuesLogged = true;
  private static boolean areTestingValuesLogged = true;
  private static boolean areLowPriorityValuesLogged = true;
  private static boolean areSimulationValuesLogged = true;

  public enum LogType {
    ELECTRICAL,
    DASHBOARD,
    TESTING,
    LOW_PRIORITY,
    SIMULATION,
    ALWAYS_LOGGED
  }

  /**
   * 
   * @param isEnabled Whether electrical values are logged. Default is true;
   */
  public static void setElectricalEnabled(boolean isEnabled) {
    areElectricalValuesLogged = isEnabled;
  }

  /**
   * 
   * @param isEnabled Whether dashboard values are logged. Default is true;
   */
  public static void setDashboardEnabled(boolean isEnabled) {
    areDashboardValuesLogged = isEnabled;
  }

  /**
   * 
   * @param isEnabled Whether testing values are logged. Default is true;
   */
  public static void setTestingEnabled(boolean isEnabled) {
    areTestingValuesLogged = isEnabled;
  }

  /**
   * 
   * @param isEnabled Whether low priority values are logged. Default is true;
   */
  public static void setLowPriorityEnabled(boolean isEnabled) {
    areLowPriorityValuesLogged = isEnabled;
  }

  /**
   * 
   * @param isEnabled Whether simulation values are logged. Default is true;
   */
  public static void setSimulationEnabled(boolean isEnabled) {
    areSimulationValuesLogged = isEnabled;
  }

  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, byte[] value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }

   /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, byte[][] value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }

  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, boolean value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }

  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, BooleanSupplier value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }

  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, boolean[] value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }

  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, boolean[][] value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }

  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, int value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }

  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, IntSupplier value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }

  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, int[] value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }

  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, int[][] value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }

  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, long value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }

  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, LongSupplier value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }

  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, long[] value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }

  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, long[][] value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }

  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, float value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }

  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * <p>This method saves the float value with unit metadata that is compatible with AdvantageScope.
   * The raw value preserves the <b>user-specified unit</b>.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param unit The unit to save as metadata.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, float value, Unit unit, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }

  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * <p>This method saves the float value with unit metadata that is compatible with AdvantageScope.
   * The raw value preserves the <b>user-specified unit</b>.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param unit The unit to save as metadata.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, float value, String unit, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }
  
  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, float[] value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }
  
  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, float[][] value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }
  
  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, double value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }
  
  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * <p>This method saves the double value with unit metadata that is compatible with
   * AdvantageScope. The raw value preserves the <b>user-specified unit</b>.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param unit The unit to save as metadata.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, double value, Unit unit, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }
  
  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * <p>This method saves the double value with unit metadata that is compatible with
   * AdvantageScope. The raw value preserves the <b>user-specified unit</b>.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param unit The unit to save as metadata.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, double value, String unit, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }
  
  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, DoubleSupplier value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }
  
  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, double[] value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }
  
  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, double[][] value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }
  
  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, String value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }
  
  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, String[] value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }
  
  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static void recordOutput(String key, String[][] value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }
  
  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param <E> The enum type.
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static <E extends Enum<E>> void recordOutput(String key, E value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }
  
  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param <E> The enum type.
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static <E extends Enum<E>> void recordOutput(String key, E[] value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }
  
  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param <E> The enum type.
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static <E extends Enum<E>> void recordOutput(String key, E[][] value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }

  
  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * <p>This method saves the unit value with metadata that is compatible with AdvantageScope. The
   * raw value uses the <b>user-specified unit</b>, not the base unit.
   *
   * @param <U> The unit type.
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static <U extends Unit> void recordOutputMeasure(String key, Measure<U> value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutputMeasure("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutputMeasure("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutputMeasure(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutputMeasure(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutputMeasure(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutputMeasure(key, value);
    }
  }
  
  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * <p>This method serializes a single object as a struct. Example usage: {@code
   * recordOutput("MyPose", Pose2d.struct, new Pose2d())}
   *
   * @param <T> The struct type.
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param struct The struct serialization object.
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static <T> void recordOutput(String key, Struct<T> struct, T value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, struct, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, struct, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, struct, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, struct, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, struct, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, struct, value);
    }
  }
  
  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method serializes an array of objects as a struct. Example usage: {@code
   * recordOutput("MyPoses", Pose2d.struct, new Pose2d(), new Pose2d()); recordOutput("MyPoses",
   * Pose2d.struct, new Pose2d[] {new Pose2d(), new Pose2d()}); }
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param <T> The struct type.
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param struct The struct serialization object.
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  @SuppressWarnings("unchecked")
  public static <T> void recordOutput(String key, Struct<T> struct, LogType type, T... value) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, struct, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, struct, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, struct, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, struct, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, struct, value);}
      case ALWAYS_LOGGED -> Logger.recordOutput(key, struct, value);
    }
  }
  
  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param <T> The struct type.
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param struct The struct serialization object.
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static <T> void recordOutput(String key, Struct<T> struct, T[][] value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, struct, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, struct, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, struct, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, struct, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, struct, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, struct, value);
    }
  }
  
  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method serializes a single object as a protobuf. Protobuf should only be used for
   * objects that do not support struct serialization. Example usage: {@code recordOutput("MyPose",
   * Pose2d.proto, new Pose2d())}
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param <T> The value type.
   * @param <MessageType> The protobuf message type.
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param proto The protobuf serialization object.
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static <T, MessageType extends ProtoMessage<?>> void recordOutput(String key, Protobuf<T, MessageType> proto, T value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, proto, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, proto, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, proto, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, proto, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, proto, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, proto, value);
    }
  }
  
  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method serializes a single object as a struct or protobuf automatically. Struct is
   * preferred if both methods are supported.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param <T> The object type.
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static <T extends WPISerializable> void recordOutput(String key, T value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }
  
   /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method serializes an array of objects as a struct automatically. Top-level protobuf
   * arrays are not supported.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param <T> The object type.
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  @SuppressWarnings("unchecked")
  public static <T extends StructSerializable> void recordOutput(String key, LogType type, T... value) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }
  
  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method serializes an array of objects as a struct automatically. Top-level protobuf
   * arrays are not supported.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param <T> The object type.
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static <T extends StructSerializable> void recordOutput(String key, T[][] value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }
  
  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method serializes a single object as a struct or protobuf automatically. Struct is
   * preferred if both methods are supported.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param <R> The record type.
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static <R extends Record> void recordOutput(String key, R value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }
  
  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method serializes an array of objects as a struct automatically. Top-level protobuf
   * arrays are not supported.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param <R> The record type.
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  @SuppressWarnings("unchecked")
  public static <R extends Record> void recordOutput(String key, LogType type, R... value) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }
  
  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>This method serializes an array of objects as a struct automatically. Top-level protobuf
   * arrays are not supported.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param <R> The record type.
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard.
   */
  public static <R extends Record> void recordOutput(String key, R[][] value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }

  /**
   * Records a single output field for easy access when viewing the log. On the simulator, use this
   * method to record extra data based on the original inputs.
   *
   * <p>The current position of the Mechanism2d is logged once as a set of nested fields. If the
   * position is updated, this method must be called again.
   *
   * <p>This method is <b>not thread-safe</b> and should only be called from the main thread. Check
   * the <a href=
   * "https://docs.advantagekit.org/getting-started/common-issues/multithreading">documentation</a>
   * for details.
   *
   * @param key The name of the field to record. It will be stored under "/RealOutputs" or
   *     "/ReplayOutputs"
   * @param value The value of the field.
   * @param type The type of the logged value. Logging can be enabled/disabled by type
   *     (except for ALWAYS_LOGGED values). ELECTRICAL and DASHBOARD values will be further
   *     subcategorized under /electrical or /dashboard. (99% chance this is SIMULATION)
   */
  public static void recordOutput(String key, LoggedMechanism2d value, LogType type) {
    switch (type) {
      case ELECTRICAL -> { if (areElectricalValuesLogged) Logger.recordOutput("electrical/" + key, value); }
      case DASHBOARD -> { if (areDashboardValuesLogged) Logger.recordOutput("dashboard/" + key, value); }
      case TESTING -> { if (areTestingValuesLogged) Logger.recordOutput(key, value); }
      case LOW_PRIORITY -> { if (areLowPriorityValuesLogged) Logger.recordOutput(key, value); }
      case SIMULATION -> { if (areSimulationValuesLogged) Logger.recordOutput(key, value); }
      case ALWAYS_LOGGED -> Logger.recordOutput(key, value);
      }
  }
}