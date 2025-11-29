<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>JavaScript Quiz Game</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
        }
        .container {
            text-align: center;
            background: white;
            padding: 40px;
            border-radius: 10px;
            box-shadow: 0 10px 25px rgba(0,0,0,0.2);
        }
        h1 { color: #333; }
        p { color: #666; font-size: 16px; }
        button {
            background: #667eea;
            color: white;
            border: none;
            padding: 12px 30px;
            font-size: 16px;
            border-radius: 5px;
            cursor: pointer;
            margin-top: 20px;
        }
        button:hover {
            background: #764ba2;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1> JavaScript Quiz Game</h1>
        <p>Open Developer Console (F12) and click the button below to start!</p>
        <button onclick="runQuiz()">Start Quiz</button>
    </div>

    <script>

        
        const quizQuestions = [
          {
            question: "What is the capital of France?",
            answer: "paris"
          },
          {
            question: "Which planet is known as the Red Planet?",
            answer: "mars"
          },
          {
            question: "What is the largest ocean on Earth?",
            answer: "pacific ocean"
          },
          {
            question: "Who wrote 'Romeo and Juliet'?",
            answer: "william shakespeare"
          },
          {
            question: "What is the chemical symbol for Gold?",
            answer: "au"
          },
          {
            question: "In what year did World War II end?",
            answer: "1945"
          },
          {
            question: "What is the smallest prime number?",
            answer: "2"
          },
          {
            question: "Which country is home to the kangaroo?",
            answer: "australia"
          },
          {
            question: "What does HTML stand for?",
            answer: "hypertext markup language"
          },
          {
            question: "Who is known as the 'Father of Computers'?",
            answer: "charles babbage"
          }
        ];

        function runQuiz() {
          let score = 0;
          const totalQuestions = quizQuestions.length;

          console.clear();
          console.log("╔════════════════════════════════════════╗");
          console.log("║   Welcome to the JavaScript Quiz!   ║");
          console.log("╚════════════════════════════════════════╝");
          console.log(Total Questions: ${totalQuestions});
          console.log("Instructions: Answer each question carefully.\n");

          alert(Welcome to the JavaScript Quiz Game!\n\nYou will be asked ${totalQuestions} questions.\n\nGood Luck! 🎮);

          for (let i = 0; i < totalQuestions; i++) {
            const questionNumber = i + 1;
            const currentQuestion = quizQuestions[i];

            console.log(\n────────────────────────────────────────);
            console.log(Question ${questionNumber}/${totalQuestions});
            console.log(────────────────────────────────────────);
            console.log(currentQuestion.question);

            const userInput = prompt(
              Question ${questionNumber}/${totalQuestions}\n\n${currentQuestion.question}\n\nYour answer:
            );

            if (userInput === null) {
              console.log("❌ Quiz cancelled by user.");
              alert("You cancelled the quiz. Your progress has been reset.");
              return;
            }

            const normalizedInput = userInput.trim().toLowerCase();
            const correctAnswer = currentQuestion.answer.toLowerCase();

            console.log(Your answer: "${normalizedInput}");

            if (normalizedInput === correctAnswer) {
              score++;
              console.log(✅ CORRECT!);
              console.log(Current Score: ${score}/${questionNumber});
              alert(✅ Correct!\n\nYour answer: "${normalizedInput}" is correct!\n\nCurrent Score: ${score}/${questionNumber});
            } else {
              console.log(❌ INCORRECT!);
              console.log(Your answer: "${normalizedInput}");
              console.log(Correct answer: "${correctAnswer}");
              console.log(Current Score: ${score}/${questionNumber});
              alert(❌ Incorrect!\n\nYour answer: "${normalizedInput}"\nCorrect answer: "${correctAnswer}"\n\nCurrent Score: ${score}/${questionNumber});
            }
          }

          displayFinalScore(score, totalQuestions);
        }

        function displayFinalScore(score, total) {
          const percentage = ((score / total) * 100).toFixed(2);
          let performanceMessage = "";

          if (percentage === "100") {
            performanceMessage = "🌟 Perfect Score! You're a Quiz Master!";
          } else if (percentage >= 80) {
            performanceMessage = "🎉 Excellent Performance! Well done!";
          } else if (percentage >= 60) {
            performanceMessage = "👍 Good Job! Keep improving!";
          } else if (percentage >= 40) {
            performanceMessage = "📚 You can do better! Practice more!";
          } else {
            performanceMessage = "💪 Don't give up! Try again later!";
          }

          console.log("\n╔════════════════════════════════════════╗");
          console.log("║       QUIZ COMPLETED!       ║");
          console.log("╚════════════════════════════════════════╝");
          console.log(\nFinal Score: ${score}/${total});
          console.log(Percentage: ${percentage}%);
          console.log(Status: ${performanceMessage}\n);

          alert(Quiz Complete!\n\n📊 Final Score: ${score}/${total}\n📈 Percentage: ${percentage}%\n\n${performanceMessage});
        }

        function restartQuiz() {
          console.clear();
          runQuiz();
        }
    </script>
</body>
</html>
