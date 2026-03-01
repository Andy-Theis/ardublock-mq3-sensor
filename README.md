# MQ-3 Ardublock Sensor Block

Custom Ardublock block for reading the MQ-3 alcohol sensor using Arduino.

## Features

- Reads analog value from MQ-3 sensor
- Fully integrated into Ardublock GUI
- Generates Arduino code automatically
- Compatible with Arduino Uno, Nano, Mega, ESP32 (analog mode)

## Generated Arduino Code

Example:

int value = analogRead(A0);

## Project Structure

src/main/java/
Java code generator for Ardublock

src/main/resources/
Block definition and language files

## Installation

1. Copy files into Ardublock source
2. Build using Maven:
   
   mvn clean package

3. Run:

   java -jar ardublock.jar

## Usage

Drag "MQ-3 Alkoholwert" block into your Ardublock project and select analog pin.

## Author

Andreas Theis