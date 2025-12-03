let display;
let currentValue = '0';
let previousValue = '';
let operation = '';

window.onload = function() {
    display = document.getElementById('display');
    display.textContent = '0';
};

function appendNumber(num) {
    if (currentValue === '0') {
        currentValue = num;
    } else {
        currentValue += num;
    }
    display.textContent = currentValue;
}

function clearDisplay() {
    currentValue = '0';
    previousValue = '';
    operation = '';
    display.textContent = '0';
}

function deleteLast() {
    if (currentValue.length > 1) {
        currentValue = currentValue.slice(0, -1);
    } else {
        currentValue = '0';
    }
    display.textContent = currentValue;
}

function setOperation(op) {
    if (op === 'sqrt') {
        let num = parseFloat(currentValue);
        if (num < 0) {
            display.textContent = 'Error';
            setTimeout(() => { currentValue = '0'; display.textContent = '0'; }, 1500);
            return;
        }
        currentValue = Math.sqrt(num).toString();
        display.textContent = currentValue;
        return;
    }
    
    if (previousValue && operation) {
        calculate();
    }
    previousValue = currentValue;
    currentValue = '0';
    operation = op;
}

function calculate() {
    if (!previousValue || !operation) return;
    
    let num1 = parseFloat(previousValue);
    let num2 = parseFloat(currentValue);
    let result = 0;
    
    switch(operation) {
        case 'add': result = num1 + num2; break;
        case 'subtract': result = num1 - num2; break;
        case 'multiply': result = num1 * num2; break;
        case 'divide': 
            if (num2 === 0) {
                display.textContent = 'Error';
                setTimeout(() => { currentValue = '0'; display.textContent = '0'; }, 1500);
                return;
            }
            result = num1 / num2;
            break;
        case 'power': result = Math.pow(num1, num2); break;
        case 'percentage': result = (num1 * num2) / 100; break;
    }
    
    currentValue = result.toString();
    display.textContent = currentValue;
    previousValue = '';
    operation = '';
}
