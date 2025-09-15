const express = require('express');
const openai = require('openai');
const bodyParser = require('body-parser');

const app = express();
const port = 3000; // Replace with your desired port number

// Configure the OpenAI API
const openaiApiKey = 'YOUR_OPENAI_API_KEY'; // Replace with your OpenAI API key
const openaiClient = new openai.LanguageModelAPI(openaiApiKey);

// Middleware
app.use(bodyParser.json());

// API endpoint to receive messages from the Android app
app.post('/api/chat', async (req, res) => {
    const userMessage = req.body.message;

    try {
        // Call the OpenAI API to get the chatbot's response
        const response = await openaiClient.createCompletion({
            engine: 'text-davinci-002', // You can choose another engine if needed
            prompt: userMessage,
            max_tokens: 100, // Adjust the number of tokens to control response length
            stop: '\n', // Stop generating text after the first line break (to get a single response)
        });

        // Extract the chatbot's response
        const chatbotResponse = response.data.choices[0].text.trim();

        res.json({ message: chatbotResponse });
    } catch (error) {
        console.error('Error processing the message:', error.message);
        res.status(500).json({ error: 'Failed to process the message.' });
    }
});

// Start the server
app.listen(port, () => {
    console.log(`Server is running on http://localhost:${port}`);
});
