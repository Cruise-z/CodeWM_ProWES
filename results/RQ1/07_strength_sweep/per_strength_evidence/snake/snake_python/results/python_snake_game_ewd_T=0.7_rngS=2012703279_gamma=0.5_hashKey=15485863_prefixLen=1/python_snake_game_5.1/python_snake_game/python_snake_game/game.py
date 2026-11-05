"""
Game orchestration module for the Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Manages the overall game state and execution flow.
    
    This class orchestrates the game components, handles user input,
    updates game state, and controls the main game loop.
    """
    
    def __init__(self, width: int = 800, height: int = 600, segment_size: int = 20) -> None:
        """
        Initialize the game with specified dimensions and segment size.
        
        Args:
            width: Width of the game window in pixels
            height: Height of the game window in pixels
            segment_size: Size of each grid segment in pixels
        """
        # Game window dimensions
        self.width = width
        self.height = height
        self.segment_size = segment_size
        
        # Calculate grid dimensions based on window size
        self.grid_width = width // segment_size
        self.grid_height = height // segment_size
        
        # Initialize game components
        self.snake = Snake(
            initial_position=(self.grid_width // 2 * segment_size, 
                             self.grid_height // 2 * segment_size),
            segment_size=segment_size
        )
        self.food = Food(
            grid_width=self.grid_width,
            grid_height=self.grid_height,
            segment_size=segment_size
        )
        self.collision = Collision(
            grid_width=self.grid_width,
            grid_height=self.grid_height,
            segment_size=segment_size
        )
        
        # Game state
        self.running = False
        self.score = 0
        self.clock = pygame.time.Clock()
        
        # Pygame setup
        self.screen = pygame.display.set_mode((width, height))
        pygame.display.set_caption("Snake Game")
    
    def handle_input(self) -> None:
        """
        Handle keyboard input for snake direction changes.
        
        Processes pygame events to detect key presses and update snake direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))
    
    def update(self) -> None:
        """
        Update game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        if self.collision.check_food_collision(self.snake, self.food):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
        
        # Check for game over conditions
        if self.collision.check_game_over(self.snake):
            self.running = False
    
    def draw(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, and score display.
        """
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self.snake.get_body_positions():
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color for snake
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw the food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color for food
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
        # Display score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the game execution flow until the game ends.
        
        Returns:
            A status message indicating how the game ended
        """
        self.running = True
        
        while self.running:
            # Handle input events
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Draw everything
            self.draw()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
        
        # Return game status
        return "Game Over! Final Score: " + str(self.score)
    
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        
        Resets the snake, food, score, and game state.
        """
        self.snake.reset(
            initial_position=(self.grid_width // 2 * self.segment_size, 
                             self.grid_height // 2 * self.segment_size)
        )
        self.food.generate_food()
        self.score = 0
        self.running = False