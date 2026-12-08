const questionsDiv = document.getElementById("questions");
const submitButton = document.getElementById("submit");
const resultsDiv = document.getElementById("results");


const quizQuestions = [
       {
        question: "What is Artificial Intelligence?",
        answers: [
            "A Virtual Assistant",
            "A Calculator",
            "The Application of computer systems able to perform tasks or produce output normally requiring human intelligence, especially by applying machine learning techniques to large collections of data.",
            "Software To keep secured records"
        ],
        correct: 2
    },
    {
        question: "An employee needs to submit a project deadline by 5pm on Friday. When would be the appropriate time to use Artificial Intelligence on a private project?",
        answers: [
            "to help with the brainstorming process",
            "To generate the code and content without doing the work themselves",
            "To generate confidential reports",
            "To keep secured records"
        ],
        correct: 0
    },
    {
        question: "When was Artificial Intelligence first released?",
        answers: [
            "1954",
            "1956",
            "2000",
            "2021"
        ],
        correct: 1
    },
    {
        question: "A coworker was caught using AI for confidential information? Who do you go to to report the issue?",
        answers: ["HR", "Assistant Manager", "General Manager", "Do not report incident" ],
        correct: 2
    },
     {
        question: "What was the name of the first AI ChatBot?",
        answers: ["JARVIS", "ChatGPT", "Copilot", "ELIZA" ],
        correct: 3
    },
     {
        question: "When using Artificial Intelligence when is it ok to provide sensitive information?",
        answers: ["always", "never", "it depends on the information", "sometimes" ],
        correct: 1
    },
       {
        question: "Can you use generative AI to generate promotional advertisements?",
        answers: ["Yes, Always", "Yes, with permission from management", "No, it's never allowed", "Sometimes" ],
        correct: 1
    },
    {
        question: "Is it ok to use Artificial Intelligence to generate code?",
        answers: ["Yes, always", "Yes, but as a tool to help fully understand the materials not just to write the code for you", "No, it's never allowed", "Sometimes"],
        correct: 1
    },
    {
        question: "Is it ok to trust artificial intelligence with your stock portfolio or investments",
        answers: ["never", "absolutely always", "it depends on what information is shared", "always"],
        correct: 0
    },

     //
    {
        question: "Should you report a coworker to management for using Artificial Intelligence if it was strictly against project policy or should you leave it be?",
        answers: ["Yes, especially if the rules were outlined", "No its none of my business", "It depends on what it was used for", "Ask a coworker for advice on what you should do"],
        correct: 0
    },
    

    
];
// Generate Questions
quizQuestions.forEach((q, index) => {
    //generate the html 
    let html = `
        <div class="question-block">
            <h3>${index + 1}. ${q.question}</h3>
    `;
    //calculate answers
    q.answers.forEach((answer, answerIndex) => {
     html += `
    <label>
        <input
            type="radio"
            name="question${index}"
            value="${answerIndex}">
    ${answer}
</label><br>
`;
    });

    html += "</div><br>";

    questionsDiv.innerHTML += html;
});


// Grade Quiz
submitButton.addEventListener("click", () => {
    let score = 0;
    quizQuestions.forEach((q, index) => {
        const selected = document.querySelector(
            `input[name="question${index}"]:checked`
        );
        if (selected && Number(selected.value) === q.correct) {
            score++;
        } else if (slected && Number (selected.value) !== q.correct) {
            score = 0;
        }
    });
    resultsDiv.textContent = `You scored ${score} out of ${quizQuestions.length}`;
});
submitButton.addEventListener("click", () => {
    let score = 0;
    let results = "";
    let pass = ""; 
    let fail = "";
quizQuestions.forEach((q, index) => {
    const selected = document.querySelector(`input[name="question${index}"]:checked`);
    let localAnswer = "No Answer";
    if (selected) {
        localAnswer = q.answers[selected.value];
    } else if (selected.value === 0) {
        localAnswer = 0;
    }
    if (Number(selected.value) === q.correct) {
        score++;
    } else if (Number(selected.value) !== q.correct) {
        score; 
    }

        results += `Question ${index + 1}: ${q.question}\n`;
        results += `Answer: ${localAnswer}\n\n`;
    });

    results += `Final Score: ${score}/${quizQuestions.length}`;
    if (score >= 7) {
        results += "\nSTATUS : PASS\n";
        results += "Congratulations! You have demonstrated satisfactory understanding of Artificial Intelligence concepts and you have successfully completed this certification quiz\n";
    } else {
        results += "\nSTATUS : FAIL\n";
        results += "A minimum score  of at least 7/10 is required to pass this course. Please review the Study materials and retake the assessment when you think you are ready."
    }

    const blob = new Blob([results], { type: "text/plain" });
    const certificationCreation = document.createElement("a");

    certificationCreation.href = URL.createObjectURL(blob);
    certificationCreation.download = "certificationResults.txt";
    certificationCreation.click();
});