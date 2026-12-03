package com.sbe.gabortraining;

import javax.baja.nre.annotations.NiagaraAction;
import javax.baja.nre.annotations.NiagaraProperty;
import javax.baja.nre.annotations.NiagaraType;
import javax.baja.sys.*;

@NiagaraType

@NiagaraProperty(
        name = "inputTemp",
        type = "double",
        defaultValue = "20.0"
)
@NiagaraProperty(
        name = "offset",
        type = "double",
        defaultValue = "0.0"
)
@NiagaraProperty(
        name = "outputTemp",
        type = "double",
        defaultValue = "0.0",
        flags = Flags.READONLY | Flags.SUMMARY
)
@NiagaraAction(
        name = "recalculate"
)
public class BTemperatureCalculator extends BComponent {

    /*+ ------------ BEGIN BAJA AUTO GENERATED CODE ------------ +*/
    /*@ $com.sbe.gabortraining.BTemperatureCalculator(3304223694)1.0$ @*/
    /* Generated Sun Aug 09 22:27:27 BST 2026 by Slot-o-Matic (c) Tridium, Inc. 2012 */

////////////////////////////////////////////////////////////////
// Property "inputTemp"
////////////////////////////////////////////////////////////////

    /**
     * Slot for the {@code inputTemp} property.
     *
     * @see #getInputTemp
     * @see #setInputTemp
     */
    public static final Property inputTemp = newProperty(0, 20.0, null);

    /**
     * Get the {@code inputTemp} property.
     *
     * @see #inputTemp
     */
    public double getInputTemp() {
        return getDouble(inputTemp);
    }

    /**
     * Set the {@code inputTemp} property.
     *
     * @see #inputTemp
     */
    public void setInputTemp(double v) {
        setDouble(inputTemp, v, null);
    }

////////////////////////////////////////////////////////////////
// Property "offset"
////////////////////////////////////////////////////////////////

    /**
     * Slot for the {@code offset} property.
     *
     * @see #getOffset
     * @see #setOffset
     */
    public static final Property offset = newProperty(0, 0.0, null);

    /**
     * Get the {@code offset} property.
     *
     * @see #offset
     */
    public double getOffset() {
        return getDouble(offset);
    }

    /**
     * Set the {@code offset} property.
     *
     * @see #offset
     */
    public void setOffset(double v) {
        setDouble(offset, v, null);
    }

////////////////////////////////////////////////////////////////
// Property "outputTemp"
////////////////////////////////////////////////////////////////

    /**
     * Slot for the {@code outputTemp} property.
     *
     * @see #getOutputTemp
     * @see #setOutputTemp
     */
    public static final Property outputTemp = newProperty(Flags.READONLY | Flags.SUMMARY, 0.0, null);

    /**
     * Get the {@code outputTemp} property.
     *
     * @see #outputTemp
     */
    public double getOutputTemp() {
        return getDouble(outputTemp);
    }

    /**
     * Set the {@code outputTemp} property.
     *
     * @see #outputTemp
     */
    public void setOutputTemp(double v) {
        setDouble(outputTemp, v, null);
    }

////////////////////////////////////////////////////////////////
// Action "recalculate"
////////////////////////////////////////////////////////////////

    /**
     * Slot for the {@code recalculate} action.
     *
     * @see #recalculate()
     */
    public static final Action recalculate = newAction(0, null);

    /**
     * Invoke the {@code recalculate} action.
     *
     * @see #recalculate
     */
    public void recalculate() {
        invoke(recalculate, null, null);
    }

////////////////////////////////////////////////////////////////
// Type
////////////////////////////////////////////////////////////////

    @Override
    public Type getType() {
        return TYPE;
    }

    public static final Type TYPE = Sys.loadType(BTemperatureCalculator.class);

    /*+ ------------ END BAJA AUTO GENERATED CODE -------------- +*/

////////////////////////////////////////////////////////////////
// Lifecycle
////////////////////////////////////////////////////////////////

    /**
     * Apelat după ce componenta este montată în arbore și pornită.
     * Fără acest calcul inițial, outputTemp ar rămâne pe valoarea
     * serializată în .bog până la prima modificare a unui input.
     */
    @Override
    public void started() throws Exception {
        super.started();
        recalc();
    }

    /**
     * Apelat de framework la orice modificare a unei proprietăți,
     * inclusiv în timpul decodării componentei din .bog la pornirea
     * stației — de aceea guard-ul isRunning().
     */
    @Override
    public void changed(Property property, Context context) {
        super.changed(property, context);

        if (!isRunning()) return;

        if (property == inputTemp || property == offset) {
            recalc();
        }
    }

////////////////////////////////////////////////////////////////
// Actions
////////////////////////////////////////////////////////////////

    /**
     * Implementarea action-ului "recalculate".
     * Slot-o-Matic generează slotul Action; corpul metodei îl scriu eu.
     */
    public void doRecalculate() {
        recalc();
    }

////////////////////////////////////////////////////////////////
// Logica de calcul
    ////////////////////////////////////////////////////////////////

    private void recalc() {
        setOutputTemp(getInputTemp() + getOffset());
    }
}