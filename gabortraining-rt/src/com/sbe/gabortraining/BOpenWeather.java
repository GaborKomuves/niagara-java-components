package com.sbe.gabortraining;

import javax.baja.nre.annotations.NiagaraAction;
import javax.baja.nre.annotations.NiagaraProperty;
import javax.baja.nre.annotations.NiagaraType;
import javax.baja.security.BPassword;
import javax.baja.sys.*;

import com.tridium.json.JSONObject;
import com.tridium.json.JSONArray;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.URL;
import java.net.URLEncoder;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.time.temporal.ChronoUnit;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

import javax.net.ssl.HttpsURLConnection;

@NiagaraType
@NiagaraProperty(
        name = "apiKey",
        type = "BPassword",
        defaultValue = "BPassword.DEFAULT"
)
@NiagaraProperty(
        name = "lastHttpCode",
        type = "int",
        defaultValue = "0",
        flags = Flags.READONLY | Flags.SUMMARY
)
@NiagaraProperty(
        name = "lastResult",
        type = "BString",
        defaultValue = "BString.make(\"Not requested\")",
        flags = Flags.READONLY | Flags.SUMMARY
)
@NiagaraProperty(
        name = "latitude",
        type = "double",
        defaultValue = "0.0"
)
@NiagaraProperty(
        name = "longitude",
        type = "double",
        defaultValue = "0.0"
)
@NiagaraProperty(
        name = "temperature",
        type = "double",
        defaultValue = "Double.NaN",
        flags = Flags.READONLY | Flags.SUMMARY
)
@NiagaraProperty(
        name = "humidity",
        type = "double",
        defaultValue = "Double.NaN",
        flags = Flags.READONLY | Flags.SUMMARY
)
@NiagaraProperty(
        name = "pressure",
        type = "double",
        defaultValue = "Double.NaN",
        flags = Flags.READONLY | Flags.SUMMARY
)
@NiagaraProperty(
        name = "windDirection",
        type = "double",
        defaultValue = "Double.NaN",
        flags = Flags.READONLY | Flags.SUMMARY
)
@NiagaraProperty(
        name = "windCompass",
        type = "BString",
        defaultValue = "BString.make(\"Unknown\")",
        flags = Flags.READONLY | Flags.SUMMARY
)
@NiagaraProperty(
        name = "pollEnabled",
        type = "boolean",
        defaultValue = "true"
)
@NiagaraProperty(
        name = "pollIntervalMinutes",
        type = "int",
        defaultValue = "10"
)
@NiagaraProperty(
        name = "lastUpdate",
        type = "BString",
        defaultValue = "BString.make(\"Never\")",
        flags = Flags.READONLY | Flags.SUMMARY
)
@NiagaraProperty(
        name = "windSpeed",
        type = "double",
        defaultValue = "Double.NaN",
        flags = Flags.READONLY | Flags.SUMMARY
)
@NiagaraProperty(
        name = "solarEnabled",
        type = "boolean",
        defaultValue = "false"
)
@NiagaraProperty(
        name = "solarRadiation",
        type = "double",
        defaultValue = "Double.NaN",
        flags = Flags.READONLY | Flags.SUMMARY
)
@NiagaraProperty(
        name = "solarHttpCode",
        type = "int",
        defaultValue = "0",
        flags = Flags.READONLY | Flags.SUMMARY
)
@NiagaraProperty(
        name = "solarResult",
        type = "BString",
        defaultValue = "BString.make(\"Disabled\")",
        flags = Flags.READONLY | Flags.SUMMARY
)
@NiagaraProperty(
        name = "solarDataTime",
        type = "BString",
        defaultValue = "BString.make(\"Not available\")",
        flags = Flags.READONLY | Flags.SUMMARY
)
@NiagaraProperty(
        name = "forecastEnabled",
        type = "boolean",
        defaultValue = "true"
)
@NiagaraProperty(
        name = "forecastMinTemp",
        type = "double",
        defaultValue = "Double.NaN",
        flags = Flags.READONLY | Flags.SUMMARY
)
@NiagaraProperty(
        name = "forecastMaxTemp",
        type = "double",
        defaultValue = "Double.NaN",
        flags = Flags.READONLY | Flags.SUMMARY
)
@NiagaraProperty(
        name = "forecastMaxWindSpeed",
        type = "double",
        defaultValue = "Double.NaN",
        flags = Flags.READONLY | Flags.SUMMARY
)
@NiagaraProperty(
        name = "forecastPrecipProb",
        type = "double",
        defaultValue = "Double.NaN",
        flags = Flags.READONLY | Flags.SUMMARY
)
@NiagaraProperty(
        name = "forecastRainTotal",
        type = "double",
        defaultValue = "Double.NaN",
        flags = Flags.READONLY | Flags.SUMMARY
)
@NiagaraProperty(
        name = "forecastSummary",
        type = "BString",
        defaultValue = "BString.make(\"Not available\")",
        flags = Flags.READONLY | Flags.SUMMARY
)
@NiagaraProperty(
        name = "forecastPeriod",
        type = "BString",
        defaultValue = "BString.make(\"Not available\")",
        flags = Flags.READONLY | Flags.SUMMARY
)
@NiagaraProperty(
        name = "forecastHttpCode",
        type = "int",
        defaultValue = "0",
        flags = Flags.READONLY | Flags.SUMMARY
)
@NiagaraProperty(
        name = "forecastResult",
        type = "BString",
        defaultValue = "BString.make(\"Not requested\")",
        flags = Flags.READONLY | Flags.SUMMARY
)
@NiagaraAction(
        name = "refresh"
)
public class BOpenWeather extends BComponent {

    // Run Slot-o-Matic after replacing this file to regenerate the slot block.
    
/*+ ------------ BEGIN BAJA AUTO GENERATED CODE ------------ +*/
/*@ $com.sbe.gabortraining.BOpenWeather(1339889619)1.0$ @*/
/* Generated Sun Nov 08 20:52:50 GMT 2026 by Slot-o-Matic (c) Tridium, Inc. 2012 */

////////////////////////////////////////////////////////////////
// Property "apiKey"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code apiKey} property.
   * @see #getApiKey
   * @see #setApiKey
   */
  public static final Property apiKey = newProperty(0, BPassword.DEFAULT, null);
  
  /**
   * Get the {@code apiKey} property.
   * @see #apiKey
   */
  public BPassword getApiKey() { return (BPassword)get(apiKey); }
  
  /**
   * Set the {@code apiKey} property.
   * @see #apiKey
   */
  public void setApiKey(BPassword v) { set(apiKey, v, null); }

////////////////////////////////////////////////////////////////
// Property "lastHttpCode"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code lastHttpCode} property.
   * @see #getLastHttpCode
   * @see #setLastHttpCode
   */
  public static final Property lastHttpCode = newProperty(Flags.READONLY | Flags.SUMMARY, 0, null);
  
  /**
   * Get the {@code lastHttpCode} property.
   * @see #lastHttpCode
   */
  public int getLastHttpCode() { return getInt(lastHttpCode); }
  
  /**
   * Set the {@code lastHttpCode} property.
   * @see #lastHttpCode
   */
  public void setLastHttpCode(int v) { setInt(lastHttpCode, v, null); }

////////////////////////////////////////////////////////////////
// Property "lastResult"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code lastResult} property.
   * @see #getLastResult
   * @see #setLastResult
   */
  public static final Property lastResult = newProperty(Flags.READONLY | Flags.SUMMARY, BString.make("Not requested"), null);
  
  /**
   * Get the {@code lastResult} property.
   * @see #lastResult
   */
  public String getLastResult() { return getString(lastResult); }
  
  /**
   * Set the {@code lastResult} property.
   * @see #lastResult
   */
  public void setLastResult(String v) { setString(lastResult, v, null); }

////////////////////////////////////////////////////////////////
// Property "latitude"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code latitude} property.
   * @see #getLatitude
   * @see #setLatitude
   */
  public static final Property latitude = newProperty(0, 0.0, null);
  
  /**
   * Get the {@code latitude} property.
   * @see #latitude
   */
  public double getLatitude() { return getDouble(latitude); }
  
  /**
   * Set the {@code latitude} property.
   * @see #latitude
   */
  public void setLatitude(double v) { setDouble(latitude, v, null); }

////////////////////////////////////////////////////////////////
// Property "longitude"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code longitude} property.
   * @see #getLongitude
   * @see #setLongitude
   */
  public static final Property longitude = newProperty(0, 0.0, null);
  
  /**
   * Get the {@code longitude} property.
   * @see #longitude
   */
  public double getLongitude() { return getDouble(longitude); }
  
  /**
   * Set the {@code longitude} property.
   * @see #longitude
   */
  public void setLongitude(double v) { setDouble(longitude, v, null); }

////////////////////////////////////////////////////////////////
// Property "temperature"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code temperature} property.
   * @see #getTemperature
   * @see #setTemperature
   */
  public static final Property temperature = newProperty(Flags.READONLY | Flags.SUMMARY, Double.NaN, null);
  
  /**
   * Get the {@code temperature} property.
   * @see #temperature
   */
  public double getTemperature() { return getDouble(temperature); }
  
  /**
   * Set the {@code temperature} property.
   * @see #temperature
   */
  public void setTemperature(double v) { setDouble(temperature, v, null); }

////////////////////////////////////////////////////////////////
// Property "humidity"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code humidity} property.
   * @see #getHumidity
   * @see #setHumidity
   */
  public static final Property humidity = newProperty(Flags.READONLY | Flags.SUMMARY, Double.NaN, null);
  
  /**
   * Get the {@code humidity} property.
   * @see #humidity
   */
  public double getHumidity() { return getDouble(humidity); }
  
  /**
   * Set the {@code humidity} property.
   * @see #humidity
   */
  public void setHumidity(double v) { setDouble(humidity, v, null); }

////////////////////////////////////////////////////////////////
// Property "pressure"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code pressure} property.
   * @see #getPressure
   * @see #setPressure
   */
  public static final Property pressure = newProperty(Flags.READONLY | Flags.SUMMARY, Double.NaN, null);
  
  /**
   * Get the {@code pressure} property.
   * @see #pressure
   */
  public double getPressure() { return getDouble(pressure); }
  
  /**
   * Set the {@code pressure} property.
   * @see #pressure
   */
  public void setPressure(double v) { setDouble(pressure, v, null); }

////////////////////////////////////////////////////////////////
// Property "windDirection"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code windDirection} property.
   * @see #getWindDirection
   * @see #setWindDirection
   */
  public static final Property windDirection = newProperty(Flags.READONLY | Flags.SUMMARY, Double.NaN, null);
  
  /**
   * Get the {@code windDirection} property.
   * @see #windDirection
   */
  public double getWindDirection() { return getDouble(windDirection); }
  
  /**
   * Set the {@code windDirection} property.
   * @see #windDirection
   */
  public void setWindDirection(double v) { setDouble(windDirection, v, null); }

////////////////////////////////////////////////////////////////
// Property "windCompass"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code windCompass} property.
   * @see #getWindCompass
   * @see #setWindCompass
   */
  public static final Property windCompass = newProperty(Flags.READONLY | Flags.SUMMARY, BString.make("Unknown"), null);
  
  /**
   * Get the {@code windCompass} property.
   * @see #windCompass
   */
  public String getWindCompass() { return getString(windCompass); }
  
  /**
   * Set the {@code windCompass} property.
   * @see #windCompass
   */
  public void setWindCompass(String v) { setString(windCompass, v, null); }

////////////////////////////////////////////////////////////////
// Property "pollEnabled"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code pollEnabled} property.
   * @see #getPollEnabled
   * @see #setPollEnabled
   */
  public static final Property pollEnabled = newProperty(0, true, null);
  
  /**
   * Get the {@code pollEnabled} property.
   * @see #pollEnabled
   */
  public boolean getPollEnabled() { return getBoolean(pollEnabled); }
  
  /**
   * Set the {@code pollEnabled} property.
   * @see #pollEnabled
   */
  public void setPollEnabled(boolean v) { setBoolean(pollEnabled, v, null); }

////////////////////////////////////////////////////////////////
// Property "pollIntervalMinutes"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code pollIntervalMinutes} property.
   * @see #getPollIntervalMinutes
   * @see #setPollIntervalMinutes
   */
  public static final Property pollIntervalMinutes = newProperty(0, 10, null);
  
  /**
   * Get the {@code pollIntervalMinutes} property.
   * @see #pollIntervalMinutes
   */
  public int getPollIntervalMinutes() { return getInt(pollIntervalMinutes); }
  
  /**
   * Set the {@code pollIntervalMinutes} property.
   * @see #pollIntervalMinutes
   */
  public void setPollIntervalMinutes(int v) { setInt(pollIntervalMinutes, v, null); }

////////////////////////////////////////////////////////////////
// Property "lastUpdate"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code lastUpdate} property.
   * @see #getLastUpdate
   * @see #setLastUpdate
   */
  public static final Property lastUpdate = newProperty(Flags.READONLY | Flags.SUMMARY, BString.make("Never"), null);
  
  /**
   * Get the {@code lastUpdate} property.
   * @see #lastUpdate
   */
  public String getLastUpdate() { return getString(lastUpdate); }
  
  /**
   * Set the {@code lastUpdate} property.
   * @see #lastUpdate
   */
  public void setLastUpdate(String v) { setString(lastUpdate, v, null); }

////////////////////////////////////////////////////////////////
// Property "windSpeed"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code windSpeed} property.
   * @see #getWindSpeed
   * @see #setWindSpeed
   */
  public static final Property windSpeed = newProperty(Flags.READONLY | Flags.SUMMARY, Double.NaN, null);
  
  /**
   * Get the {@code windSpeed} property.
   * @see #windSpeed
   */
  public double getWindSpeed() { return getDouble(windSpeed); }
  
  /**
   * Set the {@code windSpeed} property.
   * @see #windSpeed
   */
  public void setWindSpeed(double v) { setDouble(windSpeed, v, null); }

////////////////////////////////////////////////////////////////
// Property "solarEnabled"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code solarEnabled} property.
   * @see #getSolarEnabled
   * @see #setSolarEnabled
   */
  public static final Property solarEnabled = newProperty(0, false, null);
  
  /**
   * Get the {@code solarEnabled} property.
   * @see #solarEnabled
   */
  public boolean getSolarEnabled() { return getBoolean(solarEnabled); }
  
  /**
   * Set the {@code solarEnabled} property.
   * @see #solarEnabled
   */
  public void setSolarEnabled(boolean v) { setBoolean(solarEnabled, v, null); }

////////////////////////////////////////////////////////////////
// Property "solarRadiation"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code solarRadiation} property.
   * @see #getSolarRadiation
   * @see #setSolarRadiation
   */
  public static final Property solarRadiation = newProperty(Flags.READONLY | Flags.SUMMARY, Double.NaN, null);
  
  /**
   * Get the {@code solarRadiation} property.
   * @see #solarRadiation
   */
  public double getSolarRadiation() { return getDouble(solarRadiation); }
  
  /**
   * Set the {@code solarRadiation} property.
   * @see #solarRadiation
   */
  public void setSolarRadiation(double v) { setDouble(solarRadiation, v, null); }

////////////////////////////////////////////////////////////////
// Property "solarHttpCode"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code solarHttpCode} property.
   * @see #getSolarHttpCode
   * @see #setSolarHttpCode
   */
  public static final Property solarHttpCode = newProperty(Flags.READONLY | Flags.SUMMARY, 0, null);
  
  /**
   * Get the {@code solarHttpCode} property.
   * @see #solarHttpCode
   */
  public int getSolarHttpCode() { return getInt(solarHttpCode); }
  
  /**
   * Set the {@code solarHttpCode} property.
   * @see #solarHttpCode
   */
  public void setSolarHttpCode(int v) { setInt(solarHttpCode, v, null); }

////////////////////////////////////////////////////////////////
// Property "solarResult"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code solarResult} property.
   * @see #getSolarResult
   * @see #setSolarResult
   */
  public static final Property solarResult = newProperty(Flags.READONLY | Flags.SUMMARY, BString.make("Disabled"), null);
  
  /**
   * Get the {@code solarResult} property.
   * @see #solarResult
   */
  public String getSolarResult() { return getString(solarResult); }
  
  /**
   * Set the {@code solarResult} property.
   * @see #solarResult
   */
  public void setSolarResult(String v) { setString(solarResult, v, null); }

////////////////////////////////////////////////////////////////
// Property "solarDataTime"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code solarDataTime} property.
   * @see #getSolarDataTime
   * @see #setSolarDataTime
   */
  public static final Property solarDataTime = newProperty(Flags.READONLY | Flags.SUMMARY, BString.make("Not available"), null);
  
  /**
   * Get the {@code solarDataTime} property.
   * @see #solarDataTime
   */
  public String getSolarDataTime() { return getString(solarDataTime); }
  
  /**
   * Set the {@code solarDataTime} property.
   * @see #solarDataTime
   */
  public void setSolarDataTime(String v) { setString(solarDataTime, v, null); }

////////////////////////////////////////////////////////////////
// Property "forecastEnabled"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code forecastEnabled} property.
   * @see #getForecastEnabled
   * @see #setForecastEnabled
   */
  public static final Property forecastEnabled = newProperty(0, true, null);
  
  /**
   * Get the {@code forecastEnabled} property.
   * @see #forecastEnabled
   */
  public boolean getForecastEnabled() { return getBoolean(forecastEnabled); }
  
  /**
   * Set the {@code forecastEnabled} property.
   * @see #forecastEnabled
   */
  public void setForecastEnabled(boolean v) { setBoolean(forecastEnabled, v, null); }

////////////////////////////////////////////////////////////////
// Property "forecastMinTemp"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code forecastMinTemp} property.
   * @see #getForecastMinTemp
   * @see #setForecastMinTemp
   */
  public static final Property forecastMinTemp = newProperty(Flags.READONLY | Flags.SUMMARY, Double.NaN, null);
  
  /**
   * Get the {@code forecastMinTemp} property.
   * @see #forecastMinTemp
   */
  public double getForecastMinTemp() { return getDouble(forecastMinTemp); }
  
  /**
   * Set the {@code forecastMinTemp} property.
   * @see #forecastMinTemp
   */
  public void setForecastMinTemp(double v) { setDouble(forecastMinTemp, v, null); }

////////////////////////////////////////////////////////////////
// Property "forecastMaxTemp"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code forecastMaxTemp} property.
   * @see #getForecastMaxTemp
   * @see #setForecastMaxTemp
   */
  public static final Property forecastMaxTemp = newProperty(Flags.READONLY | Flags.SUMMARY, Double.NaN, null);
  
  /**
   * Get the {@code forecastMaxTemp} property.
   * @see #forecastMaxTemp
   */
  public double getForecastMaxTemp() { return getDouble(forecastMaxTemp); }
  
  /**
   * Set the {@code forecastMaxTemp} property.
   * @see #forecastMaxTemp
   */
  public void setForecastMaxTemp(double v) { setDouble(forecastMaxTemp, v, null); }

////////////////////////////////////////////////////////////////
// Property "forecastMaxWindSpeed"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code forecastMaxWindSpeed} property.
   * @see #getForecastMaxWindSpeed
   * @see #setForecastMaxWindSpeed
   */
  public static final Property forecastMaxWindSpeed = newProperty(Flags.READONLY | Flags.SUMMARY, Double.NaN, null);
  
  /**
   * Get the {@code forecastMaxWindSpeed} property.
   * @see #forecastMaxWindSpeed
   */
  public double getForecastMaxWindSpeed() { return getDouble(forecastMaxWindSpeed); }
  
  /**
   * Set the {@code forecastMaxWindSpeed} property.
   * @see #forecastMaxWindSpeed
   */
  public void setForecastMaxWindSpeed(double v) { setDouble(forecastMaxWindSpeed, v, null); }

////////////////////////////////////////////////////////////////
// Property "forecastPrecipProb"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code forecastPrecipProb} property.
   * @see #getForecastPrecipProb
   * @see #setForecastPrecipProb
   */
  public static final Property forecastPrecipProb = newProperty(Flags.READONLY | Flags.SUMMARY, Double.NaN, null);
  
  /**
   * Get the {@code forecastPrecipProb} property.
   * @see #forecastPrecipProb
   */
  public double getForecastPrecipProb() { return getDouble(forecastPrecipProb); }
  
  /**
   * Set the {@code forecastPrecipProb} property.
   * @see #forecastPrecipProb
   */
  public void setForecastPrecipProb(double v) { setDouble(forecastPrecipProb, v, null); }

////////////////////////////////////////////////////////////////
// Property "forecastRainTotal"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code forecastRainTotal} property.
   * @see #getForecastRainTotal
   * @see #setForecastRainTotal
   */
  public static final Property forecastRainTotal = newProperty(Flags.READONLY | Flags.SUMMARY, Double.NaN, null);
  
  /**
   * Get the {@code forecastRainTotal} property.
   * @see #forecastRainTotal
   */
  public double getForecastRainTotal() { return getDouble(forecastRainTotal); }
  
  /**
   * Set the {@code forecastRainTotal} property.
   * @see #forecastRainTotal
   */
  public void setForecastRainTotal(double v) { setDouble(forecastRainTotal, v, null); }

////////////////////////////////////////////////////////////////
// Property "forecastSummary"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code forecastSummary} property.
   * @see #getForecastSummary
   * @see #setForecastSummary
   */
  public static final Property forecastSummary = newProperty(Flags.READONLY | Flags.SUMMARY, BString.make("Not available"), null);
  
  /**
   * Get the {@code forecastSummary} property.
   * @see #forecastSummary
   */
  public String getForecastSummary() { return getString(forecastSummary); }
  
  /**
   * Set the {@code forecastSummary} property.
   * @see #forecastSummary
   */
  public void setForecastSummary(String v) { setString(forecastSummary, v, null); }

////////////////////////////////////////////////////////////////
// Property "forecastPeriod"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code forecastPeriod} property.
   * @see #getForecastPeriod
   * @see #setForecastPeriod
   */
  public static final Property forecastPeriod = newProperty(Flags.READONLY | Flags.SUMMARY, BString.make("Not available"), null);
  
  /**
   * Get the {@code forecastPeriod} property.
   * @see #forecastPeriod
   */
  public String getForecastPeriod() { return getString(forecastPeriod); }
  
  /**
   * Set the {@code forecastPeriod} property.
   * @see #forecastPeriod
   */
  public void setForecastPeriod(String v) { setString(forecastPeriod, v, null); }

////////////////////////////////////////////////////////////////
// Property "forecastHttpCode"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code forecastHttpCode} property.
   * @see #getForecastHttpCode
   * @see #setForecastHttpCode
   */
  public static final Property forecastHttpCode = newProperty(Flags.READONLY | Flags.SUMMARY, 0, null);
  
  /**
   * Get the {@code forecastHttpCode} property.
   * @see #forecastHttpCode
   */
  public int getForecastHttpCode() { return getInt(forecastHttpCode); }
  
  /**
   * Set the {@code forecastHttpCode} property.
   * @see #forecastHttpCode
   */
  public void setForecastHttpCode(int v) { setInt(forecastHttpCode, v, null); }

////////////////////////////////////////////////////////////////
// Property "forecastResult"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code forecastResult} property.
   * @see #getForecastResult
   * @see #setForecastResult
   */
  public static final Property forecastResult = newProperty(Flags.READONLY | Flags.SUMMARY, BString.make("Not requested"), null);
  
  /**
   * Get the {@code forecastResult} property.
   * @see #forecastResult
   */
  public String getForecastResult() { return getString(forecastResult); }
  
  /**
   * Set the {@code forecastResult} property.
   * @see #forecastResult
   */
  public void setForecastResult(String v) { setString(forecastResult, v, null); }

////////////////////////////////////////////////////////////////
// Action "refresh"
////////////////////////////////////////////////////////////////
  
  /**
   * Slot for the {@code refresh} action.
   * @see #refresh()
   */
  public static final Action refresh = newAction(0, null);
  
  /**
   * Invoke the {@code refresh} action.
   * @see #refresh
   */
  public void refresh() { invoke(refresh, null, null); }

////////////////////////////////////////////////////////////////
// Type
////////////////////////////////////////////////////////////////
  
  @Override
  public Type getType() { return TYPE; }
  public static final Type TYPE = Sys.loadType(BOpenWeather.class);

/*+ ------------ END BAJA AUTO GENERATED CODE -------------- +*/

    ////////////////////////////////////////////////////////////////
    // Background execution and automatic polling
    //
    // LOCK ORDER RULE - the whole concurrency design depends on it:
    //
    //   No component method (getter, setter, isRunning) may be called
    //   while requestLock is held.
    //
    // Every Baja accessor takes the component's own internal lock. The
    // engine thread already holds that lock when it enters changed(),
    // started() or stopped(), and then acquires requestLock. If a worker
    // thread took requestLock first and then reached for the component
    // lock through a setter, the two orders would form an ABBA cycle and
    // the station would hang with no error in the log.
    //
    // Consequences of the rule, applied below:
    //  - every value a locked section needs is read from the component
    //    BEFORE entering the section, and passed in as a parameter;
    //  - every property write happens AFTER the section is left;
    //  - requestLock guards only plain fields: weatherExecutor,
    //    scheduledPoll, requestInProgress and pollGeneration;
    //  - the lifecycle and generation counters are volatile, so the
    //    publish path can validate itself with no lock at all.
    ////////////////////////////////////////////////////////////////

    private final Object requestLock = new Object();
    private ScheduledThreadPoolExecutor weatherExecutor;
    private ScheduledFuture<?> scheduledPoll;
    private boolean requestInProgress;
    private long pollGeneration;

    // Read without the lock by the worker thread - must be volatile.
    private volatile long executionId;
    private volatile long solarGeneration;
    private volatile long forecastGeneration;

    @Override
    public void started() throws Exception {
        super.started();

        // Property writes first, while nothing is running yet.
        clearWeatherValues();
        setLastHttpCode(0);
        setLastResult("Not requested");
        clearSolarValues();
        setSolarHttpCode(0);
        setSolarResult(getSolarEnabled() ? "Not requested" : "Disabled");
        clearForecastValues();
        setForecastHttpCode(0);
        setForecastResult(getForecastEnabled() ? "Not requested" : "Disabled");

        // Values the locked section needs, read before entering it.
        final boolean pollOn = getPollEnabled();

        String failure;
        synchronized (requestLock) {
            executionId++;
            requestInProgress = false;

            weatherExecutor = new ScheduledThreadPoolExecutor(1, r -> {
                Thread thread = new Thread(r, "OpenWeather");
                thread.setDaemon(true);
                return thread;
            });
            weatherExecutor.setRemoveOnCancelPolicy(true);
            weatherExecutor.setExecuteExistingDelayedTasksAfterShutdownPolicy(false);

            // Small startup delay lets the station finish starting the component.
            failure = scheduleNextPollLocked(1000L, pollOn);
        }
        if (failure != null) {
            setLastResult(failure);
        }
    }

    @Override
    public void stopped() throws Exception {
        ScheduledThreadPoolExecutor executor;
        synchronized (requestLock) {
            // Bumping the lifecycle first invalidates every in-flight response,
            // so the property writes below cannot be overwritten by a late one.
            executionId++;
            solarGeneration++;
            forecastGeneration++;
            cancelScheduledPollLocked();
            executor = weatherExecutor;
            weatherExecutor = null;
            requestInProgress = false;
        }

        clearWeatherValues();
        setLastHttpCode(0);
        setLastResult("Component stopped");
        clearSolarValues();
        setSolarHttpCode(0);
        setSolarResult("Component stopped");
        clearForecastValues();
        setForecastHttpCode(0);
        setForecastResult("Component stopped");

        try {
            if (executor != null) {
                executor.shutdownNow();
            }
        } finally {
            super.stopped();
        }
    }

    @Override
    public void changed(Property property, Context context) {
        super.changed(property, context);

        if (property == solarEnabled) {
            final boolean solarOn = getSolarEnabled();
            final boolean active;
            synchronized (requestLock) {
                solarGeneration++;
                active = weatherExecutor != null;
            }
            if (active && isRunning()) {
                clearSolarValues();
                setSolarHttpCode(0);
                setSolarResult(solarOn ? "Awaiting next refresh" : "Disabled");
            }
            return;
        }

        if (property == forecastEnabled) {
            final boolean forecastOn = getForecastEnabled();
            final boolean active;
            synchronized (requestLock) {
                forecastGeneration++;
                active = weatherExecutor != null;
            }
            if (active && isRunning()) {
                clearForecastValues();
                setForecastHttpCode(0);
                setForecastResult(forecastOn ? "Awaiting next refresh" : "Disabled");
            }
            return;
        }

        if (property != pollEnabled && property != pollIntervalMinutes) {
            return;
        }

        if (!isRunning()) {
            return;
        }

        // Read everything the locked section needs before entering it.
        final boolean pollOn = getPollEnabled();
        final long delay = pollDelayMillis();
        // Enabling polling requests a fresh sample immediately.
        // An interval change resets the wait using the new interval.
        final long useDelay = (property == pollEnabled) ? 0L : delay;

        String failure = null;
        synchronized (requestLock) {
            if (weatherExecutor == null) {
                return;
            }
            cancelScheduledPollLocked();
            if (!requestInProgress) {
                failure = scheduleNextPollLocked(useDelay, pollOn);
            }
            // An active request will schedule its successor when it finishes.
        }
        if (failure != null) {
            setLastResult(failure);
        }
    }

    // Refresh remains available even when automatic polling is disabled.
    public void doRefresh() {
        final boolean ready;
        synchronized (requestLock) {
            ready = weatherExecutor != null;
        }
        if (!ready || !isRunning()) {
            clearWeatherValues();
            setLastHttpCode(0);
            setLastResult("Component is not running");
            return;
        }
        beginRequest(executionId, false, 0L);
    }

    private long pollDelayMillis() {
        // Invalid values below 1 minute use 1 minute; never create a tight loop.
        // Calls a component getter, so it must never run under requestLock.
        return TimeUnit.MINUTES.toMillis(Math.max(1L, getPollIntervalMinutes()));
    }

    ////////////////////////////////////////////////////////////////
    // Scheduler - plain fields only, no component access
    ////////////////////////////////////////////////////////////////

    // Called only while holding requestLock.
    private void cancelScheduledPollLocked() {
        pollGeneration++;
        if (scheduledPoll != null) {
            scheduledPoll.cancel(false);
            scheduledPoll = null;
        }
    }

    /**
     * Called only while holding requestLock. Takes pollEnabledValue as a
     * parameter instead of reading the property, and returns a diagnostic
     * message for the caller to publish after the lock is released.
     */
    private String scheduleNextPollLocked(long delayMillis, boolean pollEnabledValue) {
        cancelScheduledPollLocked();
        if (weatherExecutor == null || !pollEnabledValue || requestInProgress) {
            return null;
        }
        final long lifecycle = executionId;
        final long generation = pollGeneration;
        try {
            scheduledPoll = weatherExecutor.schedule(
                    () -> beginRequest(lifecycle, true, generation),
                    delayMillis, TimeUnit.MILLISECONDS);
            return null;
        } catch (RuntimeException ex) {
            return "Cannot schedule polling: " + ex.getClass().getSimpleName();
        }
    }

    ////////////////////////////////////////////////////////////////
    // Request start - three phases, so the lock never spans a
    // component call
    ////////////////////////////////////////////////////////////////

    private void beginRequest(long expectedLifecycle, boolean checkPollGeneration,
                              long expectedPollGeneration) {

        // Phase 1: read the component, no lock held.
        if (expectedLifecycle != executionId || !isRunning()) {
            return;
        }
        final BPassword password = getApiKey();
        final double requestedLatitude = getLatitude();
        final double requestedLongitude = getLongitude();
        final boolean requestSolarEnabled = getSolarEnabled();
        final boolean requestForecastEnabled = getForecastEnabled();

        // Phase 2: claim the slot, plain fields only.
        final ScheduledThreadPoolExecutor executor;
        final long requestId;
        final long solarRequestId;
        final long forecastRequestId;
        synchronized (requestLock) {
            if (weatherExecutor == null
                    || expectedLifecycle != executionId
                    || requestInProgress) {
                return;
            }
            if (checkPollGeneration && expectedPollGeneration != pollGeneration) {
                return;
            }
            cancelScheduledPollLocked();
            requestInProgress = true;
            executor = weatherExecutor;
            requestId = executionId;
            solarRequestId = solarGeneration;
            forecastRequestId = forecastGeneration;
        }

        // Phase 3: property writes, lock released.
        clearWeatherValues();
        setLastHttpCode(0);
        setLastResult("Request in progress");
        clearSolarValues();
        setSolarHttpCode(0);
        setSolarResult(requestSolarEnabled ? "Request in progress" : "Disabled");
        clearForecastValues();
        setForecastHttpCode(0);
        setForecastResult(requestForecastEnabled ? "Request in progress" : "Disabled");

        // Phase 4: hand the work to the single worker thread.
        try {
            executor.execute(() -> {
                try {
                    AccessController.doPrivileged((PrivilegedAction<Void>) () -> {
                        requestWeather(password, requestedLatitude,
                                requestedLongitude, requestId);
                        if (requestSolarEnabled) {
                            requestSolar(password, requestedLatitude,
                                    requestedLongitude, requestId, solarRequestId);
                        }
                        if (requestForecastEnabled) {
                            requestForecast(password, requestedLatitude,
                                    requestedLongitude, requestId, forecastRequestId);
                        }
                        return null;
                    });
                } catch (RuntimeException ex) {
                    String message = "Request failed: " + ex.getClass().getSimpleName();
                    publishResult(requestId, 0, message);
                    if (requestSolarEnabled) {
                        publishSolar(requestId, solarRequestId, 0, Double.NaN,
                                "Not available", message);
                    }
                    if (requestForecastEnabled) {
                        publishForecast(requestId, forecastRequestId, 0, null, message);
                    }
                } finally {
                    finishRequest(requestId);
                }
            });
        } catch (RuntimeException ex) {
            String message = "Cannot start request: " + ex.getClass().getSimpleName();
            final boolean pollOn = getPollEnabled();
            final long delay = pollDelayMillis();
            String failure;
            synchronized (requestLock) {
                requestInProgress = false;
                failure = scheduleNextPollLocked(delay, pollOn);
            }
            setLastResult(failure != null ? failure : message);
            if (requestSolarEnabled) {
                setSolarResult(message);
            }
            if (requestForecastEnabled) {
                setForecastResult(message);
            }
        }
    }

    /**
     * Runs on the worker thread once a request is over, successfully or not.
     * Reads the component first, then takes the lock - never the other way.
     */
    private void finishRequest(long requestId) {
        // Wait after completion, including after an HTTP error.
        // A manual Refresh also resets the automatic countdown.
        final boolean pollOn = getPollEnabled();
        final long delay = pollDelayMillis();

        String failure = null;
        synchronized (requestLock) {
            if (requestId == executionId && weatherExecutor != null) {
                requestInProgress = false;
                failure = scheduleNextPollLocked(delay, pollOn);
            }
        }
        if (failure != null && requestId == executionId && isRunning()) {
            setLastResult(failure);
        }
    }

    ////////////////////////////////////////////////////////////////
    // HTTPS request
    ////////////////////////////////////////////////////////////////

    private void requestWeather(
            BPassword password,
            double requestedLatitude,
            double requestedLongitude,
            long requestId) {

        HttpsURLConnection connection = null;
        int httpCode = 0;

        try {
            if (!Double.isFinite(requestedLatitude)
                    || requestedLatitude < -90.0
                    || requestedLatitude > 90.0
                    || !Double.isFinite(requestedLongitude)
                    || requestedLongitude < -180.0
                    || requestedLongitude > 180.0) {

                publishResult(requestId, 0, "Invalid coordinates");
                return;
            }

            String key = password == null ? null : password.getValue();

            if (key == null || key.trim().isEmpty()) {
                publishResult(requestId, 0, "API key is empty");
                return;
            }

            String address =
                    "https://api.openweathermap.org/data/2.5/weather"
                            + "?lat=" + Double.toString(requestedLatitude)
                            + "&lon=" + Double.toString(requestedLongitude)
                            + "&units=metric"
                            + "&appid="
                            + URLEncoder.encode(key.trim(), "UTF-8");

            connection = (HttpsURLConnection)
                    new URL(address).openConnection();

            connection.setRequestMethod("GET");
            connection.setConnectTimeout(10000);
            connection.setReadTimeout(10000);
            connection.setInstanceFollowRedirects(false);
            connection.setUseCaches(false);
            connection.setRequestProperty("Accept", "application/json");

            httpCode = connection.getResponseCode();

            if (httpCode != 200) {
                publishResult(
                        requestId,
                        httpCode,
                        "OpenWeather returned HTTP " + httpCode
                );
                return;
            }

            int totalBytes = 0;
            ByteArrayOutputStream body = new ByteArrayOutputStream();

            try (InputStream input = connection.getInputStream()) {
                byte[] buffer = new byte[2048];
                int count;

                while ((count = input.read(buffer)) != -1) {
                    totalBytes += count;

                    if (totalBytes > 65536) {
                        throw new java.io.IOException(
                                "Response too large"
                        );
                    }

                    if (Thread.currentThread().isInterrupted()) {
                        return;
                    }

                    body.write(buffer, 0, count);
                }
            }

            // OpenWeather returns UTF-8 JSON. Parse all values before publishing.
            JSONObject root = new JSONObject(body.toString("UTF-8"));
            JSONObject main = root.getJSONObject("main");

            double temperatureValue = readFiniteNumber(main, "temp");
            double humidityValue = readFiniteNumber(main, "humidity");
            double pressureValue = readFiniteNumber(main, "pressure");

            if (temperatureValue < -273.15
                    || humidityValue < 0.0 || humidityValue > 100.0
                    || pressureValue <= 0.0) {
                throw new IllegalArgumentException("Invalid weather values");
            }

            // Wind direction is optional; a missing value must not mean north.
            double windDirectionValue = readWindDirection(root);
            double windSpeedValue = readWindSpeed(root);

            publishWeather(
                    requestId,
                    httpCode,
                    temperatureValue,
                    humidityValue,
                    pressureValue,
                    windDirectionValue,
                    windSpeedValue
            );

        } catch (Exception ex) {
            // Do not expose the URL or API key in diagnostic messages.
            publishResult(
                    requestId,
                    httpCode,
                    (httpCode == 200
                            ? "Invalid weather response: "
                            : "Request failed: ")
                            + ex.getClass().getSimpleName()
            );
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    ////////////////////////////////////////////////////////////////
    // Optional OpenWeather Solar Irradiance API v2
    // Requires a separate Solar Irradiance subscription; off by default.
    ////////////////////////////////////////////////////////////////

    private void requestSolar(BPassword password, double latitudeValue,
                              double longitudeValue, long requestId, long solarRequestId) {
        if (!canPublishSolar(requestId, solarRequestId)) {
            return;
        }
        HttpsURLConnection connection = null;
        int httpCode = 0;
        try {
            if (!Double.isFinite(latitudeValue) || latitudeValue < -90.0
                    || latitudeValue > 90.0 || !Double.isFinite(longitudeValue)
                    || longitudeValue < -180.0 || longitudeValue > 180.0) {
                publishSolar(requestId, solarRequestId, 0, Double.NaN,
                        "Not available", "Invalid coordinates");
                return;
            }
            String key = password == null ? null : password.getValue();
            if (key == null || key.trim().isEmpty()) {
                publishSolar(requestId, solarRequestId, 0, Double.NaN,
                        "Not available", "API key is empty");
                return;
            }

            // Force UTC so date and interval selection are independent of station timezone.
            String date = LocalDate.now(ZoneOffset.UTC).toString();
            String address = "https://api.openweathermap.org/energy/2.0/solar/interval_data"
                    + "?lat=" + Double.toString(latitudeValue)
                    + "&lon=" + Double.toString(longitudeValue)
                    + "&date=" + date + "&interval=15m&tz=%2B00%3A00"
                    + "&appid=" + URLEncoder.encode(key.trim(), "UTF-8");
            connection = (HttpsURLConnection) new URL(address).openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(10000);
            connection.setReadTimeout(10000);
            connection.setInstanceFollowRedirects(false);
            connection.setUseCaches(false);
            connection.setRequestProperty("Accept", "application/json");
            httpCode = connection.getResponseCode();
            if (httpCode != 200) {
                publishSolar(requestId, solarRequestId, httpCode, Double.NaN,
                        "Not available", httpCode == 401
                                ? "HTTP 401 - check API key and Solar Irradiance subscription"
                                : "Solar API returned HTTP " + httpCode);
                return;
            }

            ByteArrayOutputStream body = new ByteArrayOutputStream();
            try (InputStream input = connection.getInputStream()) {
                byte[] buffer = new byte[2048];
                int count;
                int total = 0;
                while ((count = input.read(buffer)) != -1) {
                    total += count;
                    if (total > 262144) {
                        throw new java.io.IOException("Solar response too large");
                    }
                    if (Thread.currentThread().isInterrupted()) {
                        return;
                    }
                    body.write(buffer, 0, count);
                }
            }
            SolarSample sample = parseSolarSample(
                    new JSONObject(body.toString("UTF-8")), Instant.now());
            publishSolar(requestId, solarRequestId, httpCode, sample.ghi,
                    sample.time, "OK - model GHI, current 15 min average (W/m2)");
        } catch (Exception ex) {
            // Never expose an API URL, key or response body in diagnostics.
            publishSolar(requestId, solarRequestId, httpCode, Double.NaN,
                    "Not available", "Solar request/response failed: "
                            + ex.getClass().getSimpleName());
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    private static final class SolarSample {
        final double ghi;
        final String time;
        SolarSample(double ghi, String time) {
            this.ghi = ghi;
            this.time = time;
        }
    }

    private static SolarSample parseSolarSample(JSONObject root, Instant now)
            throws Exception {
        String date = now.atOffset(ZoneOffset.UTC).toLocalDate().toString();
        if (!date.equals(root.get("date")) || !"15m".equals(root.get("interval"))
                || !ZoneOffset.UTC.equals(ZoneOffset.of((String) root.get("tz")))) {
            throw new IllegalArgumentException("Unexpected solar date/interval/timezone");
        }
        LocalTime currentTime = now.atOffset(ZoneOffset.UTC).toLocalTime();
        int wantedMinute = (currentTime.getHour() * 60 + currentTime.getMinute()) / 15 * 15;
        JSONArray intervals = root.getJSONArray("intervals");
        SolarSample found = null;
        for (int i = 0; i < intervals.length(); i++) {
            JSONObject item = intervals.getJSONObject(i);
            LocalTime start = LocalTime.parse((String) item.get("start"));
            int startMinute = start.getHour() * 60 + start.getMinute();
            if (startMinute != wantedMinute) {
                continue;
            }
            if (found != null) {
                throw new IllegalArgumentException("Duplicate solar interval");
            }
            // Use POWER density in W/m2, not the irradiation energy in Wh/m2.
            JSONObject cloudySky = item.getJSONObject("avg_irradiance")
                    .getJSONObject("cloudy_sky");
            double ghi = readFiniteNumber(cloudySky, "ghi");
            if (ghi < 0.0) {
                throw new IllegalArgumentException("Negative solar irradiance");
            }
            found = new SolarSample(ghi, date + "T" + start.toString() + "Z");
        }
        if (found == null) {
            throw new IllegalArgumentException("Current solar interval unavailable");
        }
        return found;
    }

    /**
     * No lock: the counters are volatile and the component calls would be
     * illegal under requestLock. Toggling Solar Enabled bumps solarGeneration
     * and so invalidates any response still in flight.
     */
    private boolean canPublishSolar(long requestId, long solarRequestId) {
        return requestId == executionId && solarRequestId == solarGeneration
                && isRunning() && getSolarEnabled();
    }

    private void clearSolarValues() {
        setSolarRadiation(Double.NaN);
        setSolarDataTime("Not available");
    }

    private void publishSolar(long requestId, long solarRequestId, int httpCode,
                              double ghi, String dataTime, String result) {
        if (!canPublishSolar(requestId, solarRequestId)) {
            return;
        }
        setSolarRadiation(ghi);
        setSolarDataTime(dataTime);
        setSolarHttpCode(httpCode);
        setSolarResult(result);
    }

    ////////////////////////////////////////////////////////////////
    // 5 Day / 3 Hour Forecast - free tier, aggregated over ~24 hours
    ////////////////////////////////////////////////////////////////

    private void requestForecast(BPassword password, double latitudeValue,
                                 double longitudeValue, long requestId,
                                 long forecastRequestId) {
        if (!canPublishForecast(requestId, forecastRequestId)) {
            return;
        }
        HttpsURLConnection connection = null;
        int httpCode = 0;
        try {
            if (!Double.isFinite(latitudeValue) || latitudeValue < -90.0
                    || latitudeValue > 90.0 || !Double.isFinite(longitudeValue)
                    || longitudeValue < -180.0 || longitudeValue > 180.0) {
                publishForecast(requestId, forecastRequestId, 0, null,
                        "Invalid coordinates");
                return;
            }
            String key = password == null ? null : password.getValue();
            if (key == null || key.trim().isEmpty()) {
                publishForecast(requestId, forecastRequestId, 0, null,
                        "API key is empty");
                return;
            }

            // cnt=8 gives eight 3-hour steps on the UTC grid: 21 to 24 hours ahead.
            String address = "https://api.openweathermap.org/data/2.5/forecast"
                    + "?lat=" + Double.toString(latitudeValue)
                    + "&lon=" + Double.toString(longitudeValue)
                    + "&units=metric&cnt=8"
                    + "&appid=" + URLEncoder.encode(key.trim(), "UTF-8");

            connection = (HttpsURLConnection) new URL(address).openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(10000);
            connection.setReadTimeout(10000);
            connection.setInstanceFollowRedirects(false);
            connection.setUseCaches(false);
            connection.setRequestProperty("Accept", "application/json");

            httpCode = connection.getResponseCode();
            if (httpCode != 200) {
                publishForecast(requestId, forecastRequestId, httpCode, null,
                        "Forecast API returned HTTP " + httpCode);
                return;
            }

            ByteArrayOutputStream body = new ByteArrayOutputStream();
            try (InputStream input = connection.getInputStream()) {
                byte[] buffer = new byte[2048];
                int count;
                int total = 0;
                while ((count = input.read(buffer)) != -1) {
                    total += count;
                    if (total > 262144) {
                        throw new java.io.IOException("Forecast response too large");
                    }
                    if (Thread.currentThread().isInterrupted()) {
                        return;
                    }
                    body.write(buffer, 0, count);
                }
            }

            ForecastSample sample =
                    parseForecastSample(new JSONObject(body.toString("UTF-8")));
            publishForecast(requestId, forecastRequestId, httpCode, sample,
                    "OK - forecast updated (C, m/s, %, mm)");

        } catch (Exception ex) {
            // Never expose an API URL, key or response body in diagnostics.
            publishForecast(requestId, forecastRequestId, httpCode, null,
                    "Forecast request/response failed: "
                            + ex.getClass().getSimpleName());
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    private static final class ForecastSample {
        final double minTemp;
        final double maxTemp;
        final double maxWind;
        final double precipProbPct;
        final double rainTotalMm;
        final String summary;
        final String period;

        ForecastSample(double minTemp, double maxTemp, double maxWind,
                       double precipProbPct, double rainTotalMm,
                       String summary, String period) {
            this.minTemp = minTemp;
            this.maxTemp = maxTemp;
            this.maxWind = maxWind;
            this.precipProbPct = precipProbPct;
            this.rainTotalMm = rainTotalMm;
            this.summary = summary;
            this.period = period;
        }
    }

    private static ForecastSample parseForecastSample(JSONObject root)
            throws Exception {
        JSONArray list = root.getJSONArray("list");
        if (list.length() == 0) {
            throw new IllegalArgumentException("Empty forecast list");
        }

        double minTemp = Double.POSITIVE_INFINITY;
        double maxTemp = Double.NEGATIVE_INFINITY;
        double maxWind = Double.NaN;
        double maxPop = Double.NaN;
        double rainTotal = 0.0;
        long firstDt = 0L;
        long lastDt = 0L;

        // LinkedHashMap keeps insertion order, so ties resolve to the earliest step.
        Map<String, Integer> descriptions = new LinkedHashMap<>();

        for (int i = 0; i < list.length(); i++) {
            JSONObject item = list.getJSONObject(i);

            // Temperature is mandatory: a step without it means a malformed response.
            double temp = readFiniteNumber(item.getJSONObject("main"), "temp");
            if (temp < -273.15) {
                throw new IllegalArgumentException("Invalid forecast temperature");
            }
            minTemp = Math.min(minTemp, temp);
            maxTemp = Math.max(maxTemp, temp);

            long dt = (long) readFiniteNumber(item, "dt");
            if (i == 0) {
                firstDt = dt;
            }
            lastDt = dt;

            double wind = readNestedOptional(item, "wind", "speed");
            if (Double.isFinite(wind) && wind <= 200.0) {
                maxWind = Double.isFinite(maxWind) ? Math.max(maxWind, wind) : wind;
            }

            double pop = readOptionalFraction(item, "pop");
            if (Double.isFinite(pop)) {
                maxPop = Double.isFinite(maxPop) ? Math.max(maxPop, pop) : pop;
            }

            // A missing rain block means no rain in that step, not missing data.
            double rain = readNestedOptional(item, "rain", "3h");
            if (Double.isFinite(rain)) {
                rainTotal += rain;
            }

            String description = readDescription(item);
            if (description != null) {
                Integer seen = descriptions.get(description);
                descriptions.put(description, seen == null ? 1 : seen + 1);
            }
        }

        String summary = "Not available";
        int best = 0;
        for (Map.Entry<String, Integer> entry : descriptions.entrySet()) {
            if (entry.getValue() > best) {
                best = entry.getValue();
                summary = entry.getKey();
            }
        }

        // The window ends three hours after the last step starts.
        String period = Instant.ofEpochSecond(firstDt).toString()
                + " .. " + Instant.ofEpochSecond(lastDt + 10800L).toString();

        return new ForecastSample(minTemp, maxTemp, maxWind,
                Double.isFinite(maxPop) ? maxPop * 100.0 : Double.NaN,
                rainTotal, summary, period);
    }

    private static double readNestedOptional(JSONObject parent, String objectKey,
                                             String field) {
        try {
            double value = readFiniteNumber(parent.getJSONObject(objectKey), field);
            return value >= 0.0 ? value : Double.NaN;
        } catch (Exception ex) {
            return Double.NaN;
        }
    }

    private static double readOptionalFraction(JSONObject item, String field) {
        try {
            double value = readFiniteNumber(item, field);
            return (value >= 0.0 && value <= 1.0) ? value : Double.NaN;
        } catch (Exception ex) {
            return Double.NaN;
        }
    }

    private static String readDescription(JSONObject item) {
        try {
            Object raw = item.getJSONArray("weather").getJSONObject(0)
                    .get("description");
            return raw instanceof String ? (String) raw : null;
        } catch (Exception ex) {
            return null;
        }
    }

    /**
     * No lock, for the same reason as canPublishSolar. Toggling Forecast
     * Enabled bumps forecastGeneration and invalidates old responses.
     */
    private boolean canPublishForecast(long requestId, long forecastRequestId) {
        return requestId == executionId && forecastRequestId == forecastGeneration
                && isRunning() && getForecastEnabled();
    }

    private void clearForecastValues() {
        setForecastMinTemp(Double.NaN);
        setForecastMaxTemp(Double.NaN);
        setForecastMaxWindSpeed(Double.NaN);
        setForecastPrecipProb(Double.NaN);
        setForecastRainTotal(Double.NaN);
        setForecastSummary("Not available");
        setForecastPeriod("Not available");
    }

    private void publishForecast(long requestId, long forecastRequestId,
                                 int httpCode, ForecastSample sample, String result) {
        if (!canPublishForecast(requestId, forecastRequestId)) {
            return;
        }
        if (sample == null) {
            clearForecastValues();
        } else {
            setForecastMinTemp(sample.minTemp);           // C, units=metric
            setForecastMaxTemp(sample.maxTemp);           // C
            setForecastMaxWindSpeed(sample.maxWind);      // m/s
            setForecastPrecipProb(sample.precipProbPct);  // percent, max over window
            setForecastRainTotal(sample.rainTotalMm);     // mm cumulated
            setForecastSummary(sample.summary);
            setForecastPeriod(sample.period);             // UTC window covered
        }
        setForecastHttpCode(httpCode);
        setForecastResult(result);
    }

    /**
     * Require actual JSON numbers. Missing, null, string or non-finite values
     * fail the whole sample instead of becoming a misleading zero.
     */
    private static double readFiniteNumber(JSONObject object, String key)
            throws Exception {
        Object raw = object.get(key);
        if (!(raw instanceof Number)) {
            throw new IllegalArgumentException("Expected numeric field: " + key);
        }

        double value = ((Number) raw).doubleValue();
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Non-finite field: " + key);
        }
        return value;
    }

    private static double readWindSpeed(JSONObject root) {
        try {
            double speed = readFiniteNumber(root.getJSONObject("wind"), "speed");
            return speed >= 0.0 ? speed : Double.NaN;
        } catch (Exception ex) {
            return Double.NaN;
        }
    }

    private static double readWindDirection(JSONObject root) {
        try {
            double degrees = readFiniteNumber(root.getJSONObject("wind"), "deg");
            if (degrees < 0.0 || degrees > 360.0) {
                return Double.NaN;
            }
            return degrees == 360.0 ? 0.0 : degrees;
        } catch (Exception ex) {
            return Double.NaN;
        }
    }

    private static String toWindCompass(double degrees) {
        if (!Double.isFinite(degrees) || degrees < 0.0 || degrees > 360.0) {
            return "Unknown";
        }
        String[] compass = {"N", "NE", "E", "SE", "S", "SW", "W", "NW"};
        int sector = (int) Math.floor((degrees + 22.5) / 45.0) % 8;
        return compass[sector];
    }

    private void clearWeatherValues() {
        setTemperature(Double.NaN);
        setHumidity(Double.NaN);
        setPressure(Double.NaN);
        setWindDirection(Double.NaN);
        setWindSpeed(Double.NaN);
        setWindCompass("Unknown");
    }

    /**
     * No lock: executionId is volatile and the worker thread is single, so
     * publications are already serialised. Taking requestLock here would
     * create the ABBA cycle described at the top of this section.
     */
    private boolean isCurrentRequest(long requestId) {
        return requestId == executionId && isRunning();
    }

    /** Publish valid main fields and optional wind direction and speed. */
    private void publishWeather(
            long requestId,
            int httpCode,
            double temperatureValue,
            double humidityValue,
            double pressureValue,
            double windDirectionValue,
            double windSpeedValue) {

        if (!isCurrentRequest(requestId)) {
            return;
        }

        setTemperature(temperatureValue); // degrees Celsius: units=metric
        setHumidity(humidityValue);       // percent relative humidity
        setPressure(pressureValue);       // hPa, sea-level pressure
        setLastHttpCode(httpCode);
        setWindSpeed(windSpeedValue);         // m/s with units=metric
        setWindDirection(windDirectionValue); // degrees, direction FROM
        setWindCompass(toWindCompass(windDirectionValue));
        // Receipt time of the last valid main sample, UTC; retained on failure.
        setLastUpdate(Instant.now().truncatedTo(ChronoUnit.SECONDS).toString());
        String result = "OK - weather updated (C, %, hPa, m/s, deg)";
        if (!Double.isFinite(windDirectionValue)) {
            result += "; wind direction unavailable";
        }
        if (!Double.isFinite(windSpeedValue)) {
            result += "; wind speed unavailable";
        }
        setLastResult(result);
    }

    ////////////////////////////////////////////////////////////////
    // Publish request result
    ////////////////////////////////////////////////////////////////

    private void publishResult(
            long requestId,
            int httpCode,
            String result) {

        if (!isCurrentRequest(requestId)) {
            return;
        }

        clearWeatherValues();
        setLastHttpCode(httpCode);
        setLastResult(result);
    }
}
