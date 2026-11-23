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
        question: "When using Artificsial intelligence when is it ok to provide sensitive infomration?",
        answers: ["always", "never", "it depends on the information", "sometimes" ],
        correct: 1
    },
       {
        question: "Can you use generative AI to generate promotional advertisements?",
        answers: ["Yes, Always", "Yes, with permission from management", "No, it's never allowed", "Sometimes" ],
        correct: 1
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

    const blob = new Blob([results], { type: "text/plain" });
    const certificationCreation = document.createElement("a");

    certificationCreation.href = URL.createObjectURL(blob);
    certificationCreation.download = "certificationResults.txt";
    certificationCreation.click();
});