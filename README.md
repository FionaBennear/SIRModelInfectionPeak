# SIRModelInfectionPeak
A Java-based simulator that calculates the infection peak and the day it occurs for an infected population.

## Features
- Total population
- Initially infected individuals
- Transmission rate
- Recovery rate
- Days simulated
- IO exception handling

## Project Purpose
This project applies Java programming and the differential equation SIR model to calculate the infection peak of an infected population.

## Mathematics
- Use differential equations to represent susceptible (S), infected (I), and recovered (R) individuals. Also includes transmission rate (b), recovery rate (g), and total population (N).
- S' = -bSI/N
- I' = bSI/n -gI
- R' = gI
- Use Euler's Method to calculate S, I, and R over time using steps of size h=.01
- S(n+1) = S(n) - hbS(n)I(n)/N
- I(n+1) = I(n) + hbS(n)I(n)/N - hgI(n)
- R(n+1) = R(n) + hgI(n)
- The first time the infected population is greater than the infected population of the step before, the step before is logged as the peak infection.
- The day the peak infection occurs is calculated by multiplying the iteration by the step size(h=.01).

## How to Run
Compile and run SIRModel.java using a Java development environment such as BlueJ.

## Project Status
In development.
Want to improve:
- Input validation
- Decimal rounding in output
- Improve efficiency
- Calculate more data about the SIR population
- And more
