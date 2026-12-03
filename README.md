# Custom Java Components for Niagara N4

**Gabor Komuves | Java · Niagara N4 · Building automation · API integration**

A personal learning project connecting building automation engineering with Java component development. The supplied module targets Niagara 4.11 and uses the Baja component model.

## Components

| Component | Implemented behaviour |
| --- | --- |
| `BOpenWeather` | HTTPS requests to OpenWeather, JSON parsing, current weather outputs, configurable background polling, HTTP/result reporting, optional forecast and solar requests. |
| `BWindSensorAVW` | Rising-edge pulse counting, wind-speed calculation over an elapsed-time window, resistance-to-direction conversion, compass output, configurable calibration and input-status handling. |
| `BTemperatureCalculator` | Calculates input temperature plus a configurable offset; recalculates when relevant properties change and exposes a manual action. |
| `BEnergyOptimiser` | Component skeleton only; optimisation logic is not implemented. |

## Code to explore

Sources are under `gabortraining-rt/src/com/sbe/gabortraining/`.

The project illustrates component lifecycle methods (`started`, `stopped`, `changed`), Niagara properties and actions, scheduled background work, atomic pulse counters, input validation and external API integration. Sources also contain framework-generated Slot-o-Matic sections; those sections are not handwritten application logic.

## Requirements and build limitations

- A compatible, licensed Niagara 4.11 development environment and SDK.
- A Java toolchain compatible with that Niagara environment; the source uses Java 8 language/API features.
- The parent Niagara Gradle project and its build configuration.
- An OpenWeather API key for live weather requests; access to optional endpoints depends on the account.

This repository contains the supplied runtime submodule, not the complete standalone build. The original archive did not include root Gradle settings, the root build file or the Gradle wrapper. Integrate this submodule into the original Niagara development workspace before building. No standalone build command is claimed to work for this package.

Configure credentials in the station; do not commit real API keys, station databases or certificates. The weather API-key property defaults to `BPassword.DEFAULT` in these sources.

## Validation status

Source inspection and packaging checks only. The supplied archive contained compiled artifacts, but they were excluded from this source package. This preparation did not compile the module, execute it in Niagara, validate a physical wind sensor or make live API calls. No automated tests were supplied.

## Suggested demonstration

1. Show temperature input 20 and offset 2 producing output 22 in a running station.
2. Configure weather coordinates and an API key; show refresh results and failure handling without revealing the key.
3. Apply simulated wind inputs; explain the sampling interval, calibration and invalid-input status.

These are proposed demonstrations, not test results.

## Next improvements

- Add reproducible build configuration without distributing proprietary SDK files.
- Add tests for direction boundaries, pulse windows and invalid inputs.
- Add station screenshots and document actual runtime results.
- Implement the energy optimiser separately and describe its algorithm only once working.

## Short portfolio description

Personal Java project developing custom Niagara N4 components for weather API integration, wind-sensor processing and temperature calculations, applying building automation domain knowledge to software development.

## Attribution

Niagara and Baja are third-party platform dependencies. The package contains custom module sources and framework-generated code, not the Niagara SDK. No project-wide open-source licence has been added; confirm ownership and applicable terms before choosing one.
