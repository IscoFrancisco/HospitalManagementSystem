| Test scenario | Input | Expected result | Actual result |
| :--- | :--- | :--- | :--- |
| Create patient and doctor objects | `Patient` and `Doctor` (no-arg and parameterized constructors) | Unique IDs across both subclasses | Pass — IDs generated sequentially via `idGenerator` |
| Invalid name, age or salary | `""`, `-5`, negative salary | Safe constructor default or unchanged existing value | Pass — defaults (`Unknown`, `0`, `0.0`) or rejected setter |
| Charge 2000 to balance 5000 | Option `6`, `amount = 2000` | Balance becomes 7000 | Pass — balance became `7000.00` |
| Pay 3000 from balance 7000 | Option `7`, `amount = 3000` | Balance becomes 4000 | Pass — balance became `4000.00` |
| Pay 5000 from balance 4000 | Option `7`, `amount = 5000` | Rejected; balance unchanged | Pass — rejected, balance remained `4000.00` |
| Zero, negative or nonfinite amount | `0`, `-100`, `NaN` | Rejected; balance unchanged | Pass — rejected, balance unchanged |
| Update a doctor specialization | Option `8`, new specialization | Appointment displays updated value | Pass — appointment displays updated specialization |
| Display department / appointment | Options `3` and `4` | Correct linked objects and owned details | Pass — valid doctor/patient links and `AppointmentDetails` |
| Unknown ID or invalid menu input | ID `999`, input `"abc"` | Error message; menu continues | Pass — error message shown, menu kept running |
| Select Exit | Option `0` | Application terminates normally | Pass — loop exited cleanly |
|               |       |                 а|                                                            

![UML Class Diagram](docs/uml.png)