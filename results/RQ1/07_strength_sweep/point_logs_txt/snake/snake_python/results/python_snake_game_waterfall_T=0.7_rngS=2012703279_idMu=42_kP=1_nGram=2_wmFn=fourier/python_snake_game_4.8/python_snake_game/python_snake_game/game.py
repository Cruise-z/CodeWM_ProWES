"""
Game orchestration module for the Snake Game.

This module implements the main game loop and coordinates between
the snake, food, and collision detection components.
"""

import pygame
from typing import Optional, Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game.
    
    This class manages the game state, handles user input, updates game objects,
    and determines game outcomes.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: The width of the game screen (default: 800).
            screen_height: The height of the game screen (default: 600).
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.snake = None
        self.food = None
        self.is_running = False
        
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Snake Game")
        
        # Set up the clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Define colors
        self.WHITE = (255, 255, 255)
        self.GREEN = (0, 255, 0)
        self.RED = (255, 0, 0)
        self.BLACK = (0, 0, 0)
        
        # Initialize game objects
        self._reset_game()
    
    def _reset_game(self) -> None:
        """Reset the game state to initial conditions."""
        self.snake = Snake(
            initial_position=(self.screen_width // 2, self.screen_height // 2),
            segment_size=20,
            initial_length=3
        )
        self.food = Food(
            screen_width=self.screen_width,
            screen_height=self.screen_height,
            segment_size=20
        )
        self.is_running = True
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if game exits normally.
        """
        # Main game loop
        while self.is_running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.is_running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control the frame rate
            self.clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        return None
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for changing snake direction.
        
        Args:
            key: The key that was pressed.
        """
        if key == pygame.K_UP:
            self.snake.change_direction((0, -1))
        elif key == pygame.K_DOWN:
            self.snake.change_direction((0, 1))
        elif key == pygame.K_LEFT:
            self.snake.change_direction((-1, 0))
        elif key == pygame.K_RIGHT:
            self.snake.change_direction((1, 0))
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision checking,
        and food consumption.
        """
        if not self.is_running:
            return
        
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        snake_head = self.snake.get_head()
        food_position = self.food.get_position()
        
        # Check snake-food collision
        if Collision.check_snake_food_collision(snake_head, food_position):
            self.snake.grow()
            self.food.generate_food()
        
        # Check snake-boundary collision
        if Collision.check_snake_boundary_collision(
                snake_head, 
                self.screen_width, 
                self.screen_height
        ):
            self.is_running = False
        
        # Check snake-self collision
        if Collision.check_snake_self_collision(self.snake.get_segments()):
            self.is_running = False
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Clear the screen
        self.screen.fill(self.BLACK)
        
        # Draw the snake
        for segment in self.snake.get_segments():
            pygame.draw.rect(self.screen, self.GREEN, segment)
        
        # Draw the food
        pygame.draw.rect(self.screen, self.RED, self.food.get_position())
        
        # Update the display
        pygame.display.flip()