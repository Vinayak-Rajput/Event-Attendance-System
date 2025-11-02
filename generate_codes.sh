#!/bin/bash

# A script to generate a specified number of QR codes by calling the ticket API.

# --- Configuration ---
NUM_TICKETS=1000
API_URL="http://localhost:8080/api/tickets"
OUTPUT_DIR="qrcodes"

# --- Main Script ---

# Create the output directory if it doesn't exist
echo "Creating directory for QR codes at ./${OUTPUT_DIR}/"
mkdir -p "$OUTPUT_DIR"

echo "Starting QR code generation for ${NUM_TICKETS} tickets..."
echo "--------------------------------------------------------"

# Loop from 1 to NUM_TICKETS
for i in $(seq 1 $NUM_TICKETS)
do
  # Define the output filename for this ticket
  FILENAME="${OUTPUT_DIR}/ticket-${i}.png"

  # Use curl to call the API and save the output image
  # -s : Silent mode (don't show progress meter)
  # -X POST : Specify the request method is POST
  # -o : Specify the output file
  curl -s -X POST "$API_URL" -o "$FILENAME"

  # Check if curl was successful
  if [ $? -eq 0 ]; then
    echo "Successfully generated: ${FILENAME}"
  else
    echo "ERROR: Failed to generate ticket ${i}. Stopping."
    exit 1 # Exit the script if there's an error
  fi
done

echo "--------------------------------------------------------"
echo "Done! All ${NUM_TICKETS} QR codes have been generated in the '${OUTPUT_DIR}' directory."
```

### How to Execute This Script

Follow these three steps to run the script from your terminal (like PowerShell, Git Bash, or any Linux/macOS terminal).

**Step 1: Save the File**
Save the code above into a file named `generate_codes.sh` in the same directory as your Spring Boot project.

**Step 2: Make the Script Executable**
In your terminal, run the following command to give the script permission to be executed:
```bash
chmod +x generate_codes.sh
```

**Step 3: Run the Script**
Make sure your Spring Boot application is running first! Then, execute the script from your terminal:
```bash
./generate_codes.sh
