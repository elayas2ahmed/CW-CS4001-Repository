# GadgetShop – CS4001 Coursework

Author: **Elayas Ahmed**  
Module: **CS4001 Programming**  
Repository: `https://github.com/elayas2ahmed/CW-CS4001-Repository`

This is my implementation of the GadgetShop coursework for CS4001.  
I built the system in Java using Swing, following the exact specification from the assignment brief.  
The project contains four classes:

- `Gadget` – the base class for all gadgets  
- `Mobile` – a subclass of `Gadget` representing a mobile phone  
- `MP3` – a subclass of `Gadget` representing an MP3 player  
- `GadgetShop` – the GUI class that manages an `ArrayList<Gadget>` and provides all user interaction

The GUI follows the layout I designed:

- A **yellow background** with **black accents**
- **Buttons at the top**
- A **display/output area in the middle**
- **Input fields at the bottom**

---

## 1. Files Included

- `Gadget.java`
- `Mobile.java`
- `MP3.java`
- `GadgetShop.java`
- `README.md`

---

## 2. How I Run This Project Using Command Prompt (Windows)

### 2.1 Opening Command Prompt in the Project Folder

To run the program from the command line, I open Command Prompt directly inside my project folder:

1. I open **File Explorer**.
2. I navigate to the folder containing all my `.java` files, for example:

C:\elayasahmed\OneDrive - London Metropolitan University\gadgetshop1\GadgetShop

Code

3. I click the address bar, type:

cmd

Code

…and press **Enter**.  
This opens Command Prompt already inside the correct folder.

---

### 2.2 Compiling the Java Files

Inside Command Prompt, I compile everything with:

javac *.java

Code

If there are no errors, this creates `.class` files in the same folder.

---

### 2.3 Running the Program

Once compiled, I run the GUI using:

java GadgetShop

Code

The GadgetShop window opens, and I can:

- Add mobiles and MP3 players  
- Display all gadgets  
- Make calls  
- Download music  

---

## 3. How I Run This Project Using Git Bash

### 3.1 Opening Git Bash in the Project Folder

1. I right‑click inside the project folder.
2. I select **Git Bash Here**.

This opens Git Bash already pointing to the correct directory.

---

### 3.2 Compiling the Java Files

In Git Bash, I compile the project the same way:

javac *.java

Code

---

### 3.3 Running the Program

To launch the GUI:

java GadgetShop

