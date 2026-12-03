package com.sbe.gabortraining;

import javax.baja.nre.annotations.NiagaraProperty;
import javax.baja.nre.annotations.NiagaraType;
import javax.baja.status.BStatus;
import javax.baja.status.BStatusBoolean;
import javax.baja.status.BStatusNumeric;
import javax.baja.status.BStatusString;
import javax.baja.sys.*;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Sontay AV-W wind sensor: mercury-wetted reed switch for speed,
 * 1 kOhm potentiometer for direction (AV-W-AD only).
 *
 * Datasheet, issue 10.0:
 *   Speed      1 contact closure per 1.493 m
 *              AV (m/s) = (pulses in 1 minute / 60) * 1.493
 *              min start speed 0.5 m/s, bench tested to 90 m/s, +/-2%
 *   Direction  360 deg endless travel, 357 deg ELECTRICAL travel (+/-2 deg)
 *              0-1 kOhm over those 357 deg, resistance tolerance +/-3%
 *
 * KNOWN LIMIT - counting contacts in the station, not in hardware:
 *   The head closes its contact once per 1.493 m of air, so the pulse rate
 *   is roughly speed / 1.493 Hz: about 3 Hz at 5 m/s, 7 Hz at 10 m/s,
 *   13 Hz at 20 m/s. This component sees the contact only as often as the
 *   station executes the link, so above some rate pulses are missed and the
 *   reading is LOW - silently, with no fault. Fine for moderate wind and for
 *   simulation; a site that must measure gusts needs a pulse-counting input
 *   on the I/O module instead. That is a hardware choice, not a code one.
 *
 * The mercury-wetted switch does not bounce, so no debounce is applied;
 * a reading above maxSpeed therefore means electrical noise, not weather.
 *
 * Every calibration figure is a property, not a constant: replacing the
 * sensor, or trimming it at commissioning, is a Workbench edit.
 */
@NiagaraType

@NiagaraProperty(
        name = "pulseInput",
        type = "BStatusBoolean",
        defaultValue = "new BStatusBoolean()",
        flags = Flags.SUMMARY
)
@NiagaraProperty(
        name = "directionResistance",
        type = "BStatusNumeric",
        defaultValue = "new BStatusNumeric()",
        flags = Flags.SUMMARY
)
@NiagaraProperty(
        name = "sampleTime",
        type = "BRelTime",
        defaultValue = "BRelTime.makeSeconds(60)"
)
@NiagaraProperty(
        name = "speedFactor",
        type = "double",
        defaultValue = "1.493"
)
@NiagaraProperty(
        name = "speedOffset",
        type = "double",
        defaultValue = "0.0"
)
@NiagaraProperty(
        name = "maxSpeed",
        type = "double",
        defaultValue = "90.0"
)
@NiagaraProperty(
        name = "resistanceMin",
        type = "double",
        defaultValue = "0.0"
)
@NiagaraProperty(
        name = "resistanceMax",
        type = "double",
        defaultValue = "1000.0"
)
@NiagaraProperty(
        name = "electricalTravel",
        type = "double",
        defaultValue = "357.0"
)
@NiagaraProperty(
        name = "resistanceTolerance",
        type = "double",
        defaultValue = "5.0"
)
@NiagaraProperty(
        name = "directionOffset",
        type = "double",
        defaultValue = "0.0"
)
@NiagaraProperty(
        name = "windSpeed",
        type = "BStatusNumeric",
        defaultValue = "new BStatusNumeric()",
        flags = Flags.READONLY | Flags.SUMMARY
)
@NiagaraProperty(
        name = "windDirection",
        type = "BStatusNumeric",
        defaultValue = "new BStatusNumeric()",
        flags = Flags.READONLY | Flags.SUMMARY
)
@NiagaraProperty(
        name = "windCompass",
        type = "BStatusString",
        defaultValue = "new BStatusString()",
        flags = Flags.READONLY | Flags.SUMMARY
)
@NiagaraProperty(
        name = "pulseCount",
        type = "BStatusNumeric",
        defaultValue = "new BStatusNumeric()",
        flags = Flags.READONLY | Flags.SUMMARY
)
public class BWindSensorAVW extends BComponent {

  // Run Slot-o-Matic after replacing this file to regenerate the slot block.
  
/*+ ------------ BEGIN BAJA AUTO GENERATED CODE ------------ +*/
/*@ $com.sbe.gabortraining.BWindSensorAVW(2778086381)1.0$ @*/
/* Generated Sun Nov 15 12:59:46 GMT 2026 by Slot-o-Matic (c) Tridium, Inc. 2012 */

////////////////////////////////////////////////////////////////
// Property "pulseInput"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code pulseInput} property.
   * @see #getPulseInput
   * @see #setPulseInput
   */
  public static final Property pulseInput = newProperty(Flags.SUMMARY, new BStatusBoolean(), null);
  
  /**
   * Get the {@code pulseInput} property.
   * @see #pulseInput
   */
  public BStatusBoolean getPulseInput() { return (BStatusBoolean)get(pulseInput); }
  
  /**
   * Set the {@code pulseInput} property.
   * @see #pulseInput
   */
  public void setPulseInput(BStatusBoolean v) { set(pulseInput, v, null); }

////////////////////////////////////////////////////////////////
// Property "directionResistance"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code directionResistance} property.
   * @see #getDirectionResistance
   * @see #setDirectionResistance
   */
  public static final Property directionResistance = newProperty(Flags.SUMMARY, new BStatusNumeric(), null);
  
  /**
   * Get the {@code directionResistance} property.
   * @see #directionResistance
   */
  public BStatusNumeric getDirectionResistance() { return (BStatusNumeric)get(directionResistance); }
  
  /**
   * Set the {@code directionResistance} property.
   * @see #directionResistance
   */
  public void setDirectionResistance(BStatusNumeric v) { set(directionResistance, v, null); }

////////////////////////////////////////////////////////////////
// Property "sampleTime"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code sampleTime} property.
   * @see #getSampleTime
   * @see #setSampleTime
   */
  public static final Property sampleTime = newProperty(0, BRelTime.makeSeconds(60), null);
  
  /**
   * Get the {@code sampleTime} property.
   * @see #sampleTime
   */
  public BRelTime getSampleTime() { return (BRelTime)get(sampleTime); }
  
  /**
   * Set the {@code sampleTime} property.
   * @see #sampleTime
   */
  public void setSampleTime(BRelTime v) { set(sampleTime, v, null); }

////////////////////////////////////////////////////////////////
// Property "speedFactor"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code speedFactor} property.
   * @see #getSpeedFactor
   * @see #setSpeedFactor
   */
  public static final Property speedFactor = newProperty(0, 1.493, null);
  
  /**
   * Get the {@code speedFactor} property.
   * @see #speedFactor
   */
  public double getSpeedFactor() { return getDouble(speedFactor); }
  
  /**
   * Set the {@code speedFactor} property.
   * @see #speedFactor
   */
  public void setSpeedFactor(double v) { setDouble(speedFactor, v, null); }

////////////////////////////////////////////////////////////////
// Property "speedOffset"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code speedOffset} property.
   * @see #getSpeedOffset
   * @see #setSpeedOffset
   */
  public static final Property speedOffset = newProperty(0, 0.0, null);
  
  /**
   * Get the {@code speedOffset} property.
   * @see #speedOffset
   */
  public double getSpeedOffset() { return getDouble(speedOffset); }
  
  /**
   * Set the {@code speedOffset} property.
   * @see #speedOffset
   */
  public void setSpeedOffset(double v) { setDouble(speedOffset, v, null); }

////////////////////////////////////////////////////////////////
// Property "maxSpeed"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code maxSpeed} property.
   * @see #getMaxSpeed
   * @see #setMaxSpeed
   */
  public static final Property maxSpeed = newProperty(0, 90.0, null);
  
  /**
   * Get the {@code maxSpeed} property.
   * @see #maxSpeed
   */
  public double getMaxSpeed() { return getDouble(maxSpeed); }
  
  /**
   * Set the {@code maxSpeed} property.
   * @see #maxSpeed
   */
  public void setMaxSpeed(double v) { setDouble(maxSpeed, v, null); }

////////////////////////////////////////////////////////////////
// Property "resistanceMin"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code resistanceMin} property.
   * @see #getResistanceMin
   * @see #setResistanceMin
   */
  public static final Property resistanceMin = newProperty(0, 0.0, null);
  
  /**
   * Get the {@code resistanceMin} property.
   * @see #resistanceMin
   */
  public double getResistanceMin() { return getDouble(resistanceMin); }
  
  /**
   * Set the {@code resistanceMin} property.
   * @see #resistanceMin
   */
  public void setResistanceMin(double v) { setDouble(resistanceMin, v, null); }

////////////////////////////////////////////////////////////////
// Property "resistanceMax"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code resistanceMax} property.
   * @see #getResistanceMax
   * @see #setResistanceMax
   */
  public static final Property resistanceMax = newProperty(0, 1000.0, null);
  
  /**
   * Get the {@code resistanceMax} property.
   * @see #resistanceMax
   */
  public double getResistanceMax() { return getDouble(resistanceMax); }
  
  /**
   * Set the {@code resistanceMax} property.
   * @see #resistanceMax
   */
  public void setResistanceMax(double v) { setDouble(resistanceMax, v, null); }

////////////////////////////////////////////////////////////////
// Property "electricalTravel"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code electricalTravel} property.
   * @see #getElectricalTravel
   * @see #setElectricalTravel
   */
  public static final Property electricalTravel = newProperty(0, 357.0, null);
  
  /**
   * Get the {@code electricalTravel} property.
   * @see #electricalTravel
   */
  public double getElectricalTravel() { return getDouble(electricalTravel); }
  
  /**
   * Set the {@code electricalTravel} property.
   * @see #electricalTravel
   */
  public void setElectricalTravel(double v) { setDouble(electricalTravel, v, null); }

////////////////////////////////////////////////////////////////
// Property "resistanceTolerance"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code resistanceTolerance} property.
   * @see #getResistanceTolerance
   * @see #setResistanceTolerance
   */
  public static final Property resistanceTolerance = newProperty(0, 5.0, null);
  
  /**
   * Get the {@code resistanceTolerance} property.
   * @see #resistanceTolerance
   */
  public double getResistanceTolerance() { return getDouble(resistanceTolerance); }
  
  /**
   * Set the {@code resistanceTolerance} property.
   * @see #resistanceTolerance
   */
  public void setResistanceTolerance(double v) { setDouble(resistanceTolerance, v, null); }

////////////////////////////////////////////////////////////////
// Property "directionOffset"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code directionOffset} property.
   * @see #getDirectionOffset
   * @see #setDirectionOffset
   */
  public static final Property directionOffset = newProperty(0, 0.0, null);
  
  /**
   * Get the {@code directionOffset} property.
   * @see #directionOffset
   */
  public double getDirectionOffset() { return getDouble(directionOffset); }
  
  /**
   * Set the {@code directionOffset} property.
   * @see #directionOffset
   */
  public void setDirectionOffset(double v) { setDouble(directionOffset, v, null); }

////////////////////////////////////////////////////////////////
// Property "windSpeed"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code windSpeed} property.
   * @see #getWindSpeed
   * @see #setWindSpeed
   */
  public static final Property windSpeed = newProperty(Flags.READONLY | Flags.SUMMARY, new BStatusNumeric(), null);
  
  /**
   * Get the {@code windSpeed} property.
   * @see #windSpeed
   */
  public BStatusNumeric getWindSpeed() { return (BStatusNumeric)get(windSpeed); }
  
  /**
   * Set the {@code windSpeed} property.
   * @see #windSpeed
   */
  public void setWindSpeed(BStatusNumeric v) { set(windSpeed, v, null); }

////////////////////////////////////////////////////////////////
// Property "windDirection"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code windDirection} property.
   * @see #getWindDirection
   * @see #setWindDirection
   */
  public static final Property windDirection = newProperty(Flags.READONLY | Flags.SUMMARY, new BStatusNumeric(), null);
  
  /**
   * Get the {@code windDirection} property.
   * @see #windDirection
   */
  public BStatusNumeric getWindDirection() { return (BStatusNumeric)get(windDirection); }
  
  /**
   * Set the {@code windDirection} property.
   * @see #windDirection
   */
  public void setWindDirection(BStatusNumeric v) { set(windDirection, v, null); }

////////////////////////////////////////////////////////////////
// Property "windCompass"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code windCompass} property.
   * @see #getWindCompass
   * @see #setWindCompass
   */
  public static final Property windCompass = newProperty(Flags.READONLY | Flags.SUMMARY, new BStatusString(), null);
  
  /**
   * Get the {@code windCompass} property.
   * @see #windCompass
   */
  public BStatusString getWindCompass() { return (BStatusString)get(windCompass); }
  
  /**
   * Set the {@code windCompass} property.
   * @see #windCompass
   */
  public void setWindCompass(BStatusString v) { set(windCompass, v, null); }

////////////////////////////////////////////////////////////////
// Property "pulseCount"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code pulseCount} property.
   * @see #getPulseCount
   * @see #setPulseCount
   */
  public static final Property pulseCount = newProperty(Flags.READONLY | Flags.SUMMARY, new BStatusNumeric(), null);
  
  /**
   * Get the {@code pulseCount} property.
   * @see #pulseCount
   */
  public BStatusNumeric getPulseCount() { return (BStatusNumeric)get(pulseCount); }
  
  /**
   * Set the {@code pulseCount} property.
   * @see #pulseCount
   */
  public void setPulseCount(BStatusNumeric v) { set(pulseCount, v, null); }

////////////////////////////////////////////////////////////////
// Type
////////////////////////////////////////////////////////////////
  
  @Override
  public Type getType() { return TYPE; }
  public static final Type TYPE = Sys.loadType(BWindSensorAVW.class);

/*+ ------------ END BAJA AUTO GENERATED CODE -------------- +*/

  ////////////////////////////////////////////////////////////////
  // Counting state
  //
  // AtomicLong on purpose, NOT a synchronized block: the engine thread
  // increments while the ticker thread reads, and the ticker also calls
  // component setters, which take the component's own lock. A lock of our
  // own on this path would reproduce the ABBA cycle fixed in BOpenWeather.
  // Atomics are lock-free, so no cycle can form.
  ////////////////////////////////////////////////////////////////

  private final AtomicLong windowPulses = new AtomicLong();
  private final AtomicLong totalPulses = new AtomicLong();

  private volatile boolean lastState;
  private volatile long windowStartNanos;
  private volatile long lifecycle;

  private ScheduledThreadPoolExecutor ticker;
  private ScheduledFuture<?> tick;

  ////////////////////////////////////////////////////////////////
  // Lifecycle
  ////////////////////////////////////////////////////////////////

  @Override
  public void started() throws Exception {
    super.started();

    lifecycle++;
    windowPulses.set(0L);
    totalPulses.set(0L);
    windowStartNanos = System.nanoTime();

    // Seed from the current input: a contact already closed at start-up
    // is not a new closure, so it must not be counted.
    lastState = getPulseInput().getValue();

    setWindSpeed(new BStatusNumeric(0.0, BStatus.nullStatus));
    setPulseCount(new BStatusNumeric(0.0, BStatus.ok));
    updateDirection();

    ticker = new ScheduledThreadPoolExecutor(1, r -> {
      Thread thread = new Thread(r, "WindSensorAVW");
      thread.setDaemon(true);
      return thread;
    });
    ticker.setRemoveOnCancelPolicy(true);
    ticker.setExecuteExistingDelayedTasksAfterShutdownPolicy(false);

    scheduleTicker();
  }

  @Override
  public void stopped() throws Exception {
    ScheduledThreadPoolExecutor stopping;

    lifecycle++;            // invalidates any tick already in flight
    cancelTicker();
    stopping = ticker;
    ticker = null;

    setWindSpeed(new BStatusNumeric(getWindSpeed().getValue(), BStatus.nullStatus));
    setWindDirection(new BStatusNumeric(getWindDirection().getValue(), BStatus.nullStatus));
    setWindCompass(new BStatusString(getWindCompass().getValue(), BStatus.nullStatus));
    setPulseCount(new BStatusNumeric(getPulseCount().getValue(), BStatus.nullStatus));

    try {
      if (stopping != null) {
        stopping.shutdownNow();
      }
    } finally {
      super.stopped();
    }
  }

  @Override
  public void changed(Property property, Context cx) {
    super.changed(property, cx);
    if (!isRunning()) {
      return;
    }

    // Only inputs and calibration trigger work. Writing an output calls
    // changed() again, so acting on outputs here would recurse.
    if (property == pulseInput) {
      countEdge();
    } else if (property == directionResistance
            || property == resistanceMin
            || property == resistanceMax
            || property == electricalTravel
            || property == resistanceTolerance
            || property == directionOffset) {
      updateDirection();
    } else if (property == sampleTime) {
      scheduleTicker();
    }
  }

  ////////////////////////////////////////////////////////////////
  // Speed - counting on the engine thread, averaging on the ticker
  ////////////////////////////////////////////////////////////////

  /** One contact closure per 1.493 m of air: count the rising edge only. */
  private void countEdge() {
    BStatusBoolean in = getPulseInput();
    boolean now = in.getValue();

    if (isUsable(in.getStatus()) && now && !lastState) {
      windowPulses.incrementAndGet();
      totalPulses.incrementAndGet();
    }
    lastState = now;
  }

  private void scheduleTicker() {
    cancelTicker();
    if (ticker == null) {
      return;
    }

    // Never below one second: a tight tick would burn CPU and resolve
    // no finer than 1.493 m/s anyway, since that is one pulse.
    long periodMillis = Math.max(1000L, getSampleTime().getMillis());
    final long expected = lifecycle;

    // Restarting the schedule restarts the averaging window, otherwise
    // the first tick would divide by a window of the wrong length.
    windowPulses.set(0L);
    windowStartNanos = System.nanoTime();

    try {
      tick = ticker.scheduleWithFixedDelay(
              () -> onTick(expected),
              periodMillis, periodMillis, TimeUnit.MILLISECONDS);
    } catch (RuntimeException ex) {
      setWindSpeed(new BStatusNumeric(getWindSpeed().getValue(), BStatus.fault));
    }
  }

  private void cancelTicker() {
    if (tick != null) {
      tick.cancel(false);
      tick = null;
    }
  }

  private void onTick(long expected) {
    // A tick left over from a previous start must not publish anything.
    if (expected != lifecycle || !isRunning()) {
      return;
    }

    long now = System.nanoTime();
    long count = windowPulses.getAndSet(0L);
    double seconds = (now - windowStartNanos) / 1_000_000_000.0;
    windowStartNanos = now;

    BStatus inStatus = getPulseInput().getStatus();

    // No usable input. Hold the last value and show WHY it is held -
    // publishing 0.0 would read as "no wind" instead of "no data".
    if (!isUsable(inStatus)) {
      setWindSpeed(new BStatusNumeric(getWindSpeed().getValue(), inStatus));
      setPulseCount(new BStatusNumeric(getPulseCount().getValue(), inStatus));
      return;
    }

    setPulseCount(new BStatusNumeric(totalPulses.get(), BStatus.ok));

    if (seconds <= 0.0) {
      return;
    }

    double hz = count / seconds;
    double speed = getSpeedFactor() * hz + getSpeedOffset();

    // The switch is mercury-wetted and does not bounce, and the head is
    // bench tested to 90 m/s. Anything above that is electrical noise on
    // the input, not weather - report it as a fault, not as a gust.
    if (speed > getMaxSpeed()) {
      setWindSpeed(new BStatusNumeric(getWindSpeed().getValue(), BStatus.fault));
      return;
    }

    // Zero pulses is a legitimate reading: below 0.5 m/s the cups do not
    // turn at all, so this means "under the start speed", not still air.
    // A negative offset can push a genuine zero below zero.
    setWindSpeed(new BStatusNumeric(Math.max(0.0, speed), BStatus.ok));
  }

  ////////////////////////////////////////////////////////////////
  // Direction
  //
  // 0-1 kOhm spans 357 ELECTRICAL degrees, not 360: the vane turns
  // endlessly, but the wiper crosses a 3 deg gap. Dividing the band by
  // 360 would under-read by up to 3 deg, growing with the angle -
  // a systematic error no one spots without a reference instrument.
  ////////////////////////////////////////////////////////////////

  private void updateDirection() {
    BStatus inStatus = getDirectionResistance().getStatus();

    if (!isUsable(inStatus)) {
      holdDirection(inStatus);
      return;
    }

    double ohms = getDirectionResistance().getValue();
    double rMin = getResistanceMin();
    double rMax = getResistanceMax();
    double travel = getElectricalTravel();

    // A reversed band or a non-positive travel is a configuration error.
    if (!Double.isFinite(ohms) || !Double.isFinite(rMin)
            || !Double.isFinite(rMax) || rMax <= rMin
            || !Double.isFinite(travel) || travel <= 0.0) {
      holdDirection(BStatus.fault);
      return;
    }

    // Outside the band plus tolerance: open circuit (broken wire), short,
    // or the wiper sitting in the dead zone. None of these is a bearing.
    // Tolerance defaults to 5% to cover the pot's own +/-3%.
    double span = rMax - rMin;
    double tolerance = span * Math.max(0.0, getResistanceTolerance()) / 100.0;
    if (ohms < rMin - tolerance || ohms > rMax + tolerance) {
      holdDirection(BStatus.fault);
      return;
    }

    // Inside tolerance but slightly past an end: clamp, do not extrapolate.
    double clamped = Math.min(rMax, Math.max(rMin, ohms));

    double degrees = (clamped - rMin) / span * travel + getDirectionOffset();
    degrees = ((degrees % 360.0) + 360.0) % 360.0;   // wrap into [0, 360)

    setWindDirection(new BStatusNumeric(degrees, BStatus.ok));
    setWindCompass(new BStatusString(toCompass(degrees), BStatus.ok));
  }

  /** Keep the published values, replace only their status. */
  private void holdDirection(BStatus status) {
    setWindDirection(new BStatusNumeric(getWindDirection().getValue(), status));
    setWindCompass(new BStatusString(getWindCompass().getValue(), status));
  }

  ////////////////////////////////////////////////////////////////
  // Helpers
  ////////////////////////////////////////////////////////////////

  /**
   * Anything that means "no data" blocks the calculation. Alarm and
   * overridden pass through: the value itself is still valid.
   */
  private static boolean isUsable(BStatus status) {
    return !status.isNull()
            && !status.isFault()
            && !status.isDown()
            && !status.isStale()
            && !status.isDisabled();
  }

  private static String toCompass(double degrees) {
    if (!Double.isFinite(degrees) || degrees < 0.0 || degrees > 360.0) {
      return "Unknown";
    }
    String[] compass = {"N", "NE", "E", "SE", "S", "SW", "W", "NW"};
    int sector = (int) Math.floor((degrees + 22.5) / 45.0) % 8;
    return compass[sector];
  }
}