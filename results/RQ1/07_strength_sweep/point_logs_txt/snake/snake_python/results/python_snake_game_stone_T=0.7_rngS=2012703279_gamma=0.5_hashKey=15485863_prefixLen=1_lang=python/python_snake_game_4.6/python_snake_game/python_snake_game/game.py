"""
Game orchestration module for the Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Manages the overall game state and execution flow.
    
    This class orchestrates the game components, handles user input,
    updates game state, and renders the game screen.
    """
    
    def __init__(self, window_width: int = 800, window_height: int = 600, 
                 grid_width: int = 800, grid_height: int = 600, 
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with window and grid dimensions.
        
        Args:
            window_width: The width of the game window in pixels
            window_height: The height of the game window in pixels
            grid_width: The width of the game grid in pixels
            grid_height: The height of the game grid in pixels
            segment_size: The width and height of each snake segment and food item
        """
        # Game window setup
        self.window_width = window_width
        self.window_height = window_height
        self.screen = pygame.display.set_mode((window_width, window_height))
        pygame.display.set_caption("Snake Game")
        
        # Game grid setup
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        
        # Game components
        self.snake = Snake((grid_width // 2, grid_height // 2), segment_size)
        self.food = Food(grid_width, grid_height, segment_size)
        self.collision = Collision(grid_width, grid_height, segment_size)
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        self.score = 0
        
    def handle_input(self) -> None:
        """
        Handle keyboard input for snake direction changes.
        
        Processes pygame events to detect key presses and update the snake's direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction("UP")
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction("DOWN")
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction("LEFT")
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction("RIGHT")
                    
    def update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the snake, checking for collisions,
        and handling food consumption.
        """
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        if self.collision.check_snake_food_collision(self.snake, self.food):
            # Grow the snake
            self.snake.grow()
            # Generate new food
            self.food.generate_food()
            # Increase score
            self.score += 10
            
        # Check for boundary collision
        if self.collision.check_boundary_collision(self.snake):
            self.running = False
            
        # Check for self collision
        if self.collision.check_self_collision(self.snake):
            self.running = False
            
    def render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, and score on the game window.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self.snake.get_all_segments():
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
            
        # Draw the food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the flow of the game, including input handling,
        game state updates, and rendering.
        
        Returns:
            A string indicating the outcome of the game ('quit' or 'game_over')
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the game clock
        self.clock = pygame.time.Clock()
        
        # Start the game loop
        self.running = True
        while self.running:
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update_game_state()
            
            # Render the game
            self.render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
        # Clean up
        pygame.quit()
        
        # Return game result
        if not self.running:
            return "game_over"
        else:
            return "quit"