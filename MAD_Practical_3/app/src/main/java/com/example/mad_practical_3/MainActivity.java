package com.example.mad_practical_3;

import android.os.Bundle;
import android.widget.*;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText output;
    Button equal, clear, add, sub, mul, div, zero, one, two, three, four, five, six, seven, eight, nine;
    int val = 0;
    int currNum = 0;
    String operator = "";
    boolean secondNumber = false;
    boolean resultDisplayed = false;
    boolean firstNumberEntered = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        output = findViewById(R.id.output);
        equal = findViewById(R.id.equal);
        clear = findViewById(R.id.clear);
        add = findViewById(R.id.add);
        sub = findViewById(R.id.sub);
        mul = findViewById(R.id.mul);
        div = findViewById(R.id.div);
        zero = findViewById(R.id.zero);
        one = findViewById(R.id.one);
        two = findViewById(R.id.two);
        three = findViewById(R.id.three);
        four = findViewById(R.id.four);
        five = findViewById(R.id.five);
        six = findViewById(R.id.six);
        seven = findViewById(R.id.seven);
        eight = findViewById(R.id.eight);
        nine = findViewById(R.id.nine);

        zero.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (resultDisplayed) {
                    val = 0;
                    currNum = 0;
                    operator = "";
                    secondNumber = false;
                    firstNumberEntered = false;
                    resultDisplayed = false;
                }

                if (!secondNumber) {
                    val = val * 10;
                    firstNumberEntered = true;
                    output.setText(Integer.toString(val));
                } else {
                    currNum = currNum * 10;
                    output.setText(Integer.toString(currNum));
                }
            }
        });

        one.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (resultDisplayed) {
                    val = 0;
                    currNum = 0;
                    operator = "";
                    secondNumber = false;
                    firstNumberEntered = false;
                    resultDisplayed = false;
                }

                if (!secondNumber) {
                    val = val * 10 + 1;
                    firstNumberEntered = true;
                    output.setText(Integer.toString(val));
                } else {
                    currNum = currNum * 10 + 1;
                    output.setText(Integer.toString(currNum));
                }
            }
        });

        two.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (resultDisplayed) {
                    val = 0;
                    currNum = 0;
                    operator = "";
                    secondNumber = false;
                    firstNumberEntered = false;
                    resultDisplayed = false;
                }

                if (!secondNumber) {
                    val = val * 10 + 2;
                    firstNumberEntered = true;
                    output.setText(Integer.toString(val));
                } else {
                    currNum = currNum * 10 + 2;
                    output.setText(Integer.toString(currNum));
                }
            }
        });

        three.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (resultDisplayed) {
                    val = 0;
                    currNum = 0;
                    operator = "";
                    secondNumber = false;
                    firstNumberEntered = false;
                    resultDisplayed = false;
                }

                if (!secondNumber) {
                    val = val * 10 + 3;
                    firstNumberEntered = true;
                    output.setText(Integer.toString(val));
                } else {
                    currNum = currNum * 10 + 3;
                    output.setText(Integer.toString(currNum));
                }
            }
        });

        four.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (resultDisplayed) {
                    val = 0;
                    currNum = 0;
                    operator = "";
                    secondNumber = false;
                    firstNumberEntered = false;
                    resultDisplayed = false;
                }

                if (!secondNumber) {
                    val = val * 10 + 4;
                    firstNumberEntered = true;
                    output.setText(Integer.toString(val));
                } else {
                    currNum = currNum * 10 + 4;
                    output.setText(Integer.toString(currNum));
                }
            }
        });

        five.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (resultDisplayed) {
                    val = 0;
                    currNum = 0;
                    operator = "";
                    secondNumber = false;
                    firstNumberEntered = false;
                    resultDisplayed = false;
                }

                if (!secondNumber) {
                    val = val * 10 + 5;
                    firstNumberEntered = true;
                    output.setText(Integer.toString(val));
                } else {
                    currNum = currNum * 10 + 5;
                    output.setText(Integer.toString(currNum));
                }
            }
        });

        six.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (resultDisplayed) {
                    val = 0;
                    currNum = 0;
                    operator = "";
                    secondNumber = false;
                    firstNumberEntered = false;
                    resultDisplayed = false;
                }

                if (!secondNumber) {
                    val = val * 10 + 6;
                    firstNumberEntered = true;
                    output.setText(Integer.toString(val));
                } else {
                    currNum = currNum * 10 + 6;
                    output.setText(Integer.toString(currNum));
                }
            }
        });

        seven.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (resultDisplayed) {
                    val = 0;
                    currNum = 0;
                    operator = "";
                    secondNumber = false;
                    firstNumberEntered = false;
                    resultDisplayed = false;
                }

                if (!secondNumber) {
                    val = val * 10 + 7;
                    firstNumberEntered = true;
                    output.setText(Integer.toString(val));
                } else {
                    currNum = currNum * 10 + 7;
                    output.setText(Integer.toString(currNum));
                }
            }
        });

        eight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (resultDisplayed) {
                    val = 0;
                    currNum = 0;
                    operator = "";
                    secondNumber = false;
                    firstNumberEntered = false;
                    resultDisplayed = false;
                }

                if (!secondNumber) {
                    val = val * 10 + 8;
                    firstNumberEntered = true;
                    output.setText(Integer.toString(val));
                } else {
                    currNum = currNum * 10 + 8;
                    output.setText(Integer.toString(currNum));
                }
            }
        });

        nine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (resultDisplayed) {
                    val = 0;
                    currNum = 0;
                    operator = "";
                    secondNumber = false;
                    firstNumberEntered = false;
                    resultDisplayed = false;
                }

                if (!secondNumber) {
                    val = val * 10 + 9;
                    firstNumberEntered = true;
                    output.setText(Integer.toString(val));
                } else {
                    currNum = currNum * 10 + 9;
                    output.setText(Integer.toString(currNum));
                }
            }
        });

        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (firstNumberEntered && !secondNumber) {
                    operator = "+";
                    secondNumber = true;
                    resultDisplayed = false;
                    output.setText(operator);
                }
            }
        });

        sub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (firstNumberEntered && !secondNumber) {
                    operator = "-";
                    secondNumber = true;
                    resultDisplayed = false;
                    output.setText(operator);
                }
            }
        });

        mul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (firstNumberEntered && !secondNumber) {
                    operator = "*";
                    secondNumber = true;
                    resultDisplayed = false;
                    output.setText(operator);
                }
            }
        });

        div.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (firstNumberEntered && !secondNumber) {
                    operator = "/";
                    secondNumber = true;
                    resultDisplayed = false;
                    output.setText(operator);
                }
            }
        });

        equal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (operator.isEmpty()) {
                    return;
                }

                if (operator.equals("/") && currNum == 0) {
                    output.setText("Cannot divide by zero");
                    return;
                }

                int result = performOperation(val, currNum, operator);

                output.setText(Integer.toString(result));

                val = result;
                currNum = 0;
                operator = "";

                secondNumber = false;
                resultDisplayed = true;
            }
        });

        clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                val = 0;
                currNum = 0;
                operator = "";

                secondNumber = false;
                resultDisplayed = false;
                firstNumberEntered = false;

                output.setText("");
            }
        });

    }

    public int performOperation(int a, int b, String op) {

        if (op.equals("+")) {
            return a + b;
        }
        else if (op.equals("-")) {
            return a - b;
        }
        else if (op.equals("*")) {
            return a * b;
        }
        else if (op.equals("/")) {
            return a / b;
        }

        return 0;
    }
}