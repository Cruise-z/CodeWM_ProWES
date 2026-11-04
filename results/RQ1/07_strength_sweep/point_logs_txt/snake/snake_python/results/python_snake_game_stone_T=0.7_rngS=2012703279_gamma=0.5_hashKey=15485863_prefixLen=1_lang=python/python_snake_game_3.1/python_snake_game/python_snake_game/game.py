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
    
    This class orchestrates the game components including the snake,
    food generation, collision detection, and game loop control.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The size of each grid segment in pixels
        """
        # Game constants
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Calculate grid dimensions
        self.grid_width = screen_width // segment_size
        self.grid_height = screen_height // segment_size
        
        # Initialize game objects
        self.snake = Snake((self.grid_width // 2 * segment_size, 
                           self.grid_height // 2 * segment_size), 
                          segment_size)
        self.food = Food(self.grid_width, self.grid_height, segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        self.clock = pygame.time.Clock()
        
        # Pygame setup
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Snake Game")
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the outcome of the game ('quit' or 'game_over')
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Snake Game")
        
        # Set up clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Main game loop
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle keyboard input for snake direction
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((1, 0))
            
            # Update game state
            self.update_game_state()
            
            # Draw everything
            self.draw()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        return "quit" if not self.running else "game_over"
    
    def update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision checking, and food consumption.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        # Boundary collision
        if Collision.check_boundary_collision(self.snake, self.screen_width, 
                                            self.screen_height):
            self.running = False
            return
        
        # Self collision
        if Collision.check_self_collision(self.snake):
            self.running = False
            return
        
        # Food collision
        if Collision.check_food_collision(self.snake, self.food):
            # Grow the snake
            self.snake.grow()
            
            # Increase score
            self.score += 10
            
            # Generate new food
            self.food.reset()
    
    def draw(self) -> None:
        """
        Draw the current game state to the screen.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self.snake.body:
            segment_rect = self.snake.get_rect(segment)
            pygame.draw.rect(self.screen, (0, 255, 0), segment_rect)
        
        # Draw the food
        food_rect = self.food.get_rect()
        pygame.draw.rect(self.screen, (255, 0, 0), food_rect)
        
        # Update the display
        pygame.display.flip()
    
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self.snake.reset((self.grid_width // 2 * self.segment_size, 
                         self.grid_height // 2 * self.segment_size))
        self.food.reset()
        self.score = 0
        self.running = True