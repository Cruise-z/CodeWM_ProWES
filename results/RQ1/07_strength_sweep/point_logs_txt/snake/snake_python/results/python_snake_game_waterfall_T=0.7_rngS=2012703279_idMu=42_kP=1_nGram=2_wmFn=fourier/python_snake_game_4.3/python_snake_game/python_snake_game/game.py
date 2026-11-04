"""
Game orchestration module for the Snake Game.

This module implements the main game loop and orchestrates the interactions
between the snake, food, and collision detection systems.
"""

import pygame
import sys
from typing import Optional, Tuple

from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game logic.
    
    This class manages the game state, controls the game loop,
    and coordinates between the snake, food, and collision systems.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 game_speed: int = 10):
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: The width of the game screen in pixels.
            screen_height: The height of the game screen in pixels.
            game_speed: The speed of the game loop (frames per second).
        """
        # Initialize pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Snake Game")
        
        # Game settings
        self.game_speed = game_speed
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Initialize game objects
        self.snake = Snake()
        self.food = Food(screen_width, screen_height)
        self.running = True
        
    def handle_events(self) -> None:
        """
        Handle user input events during the game.
        
        Processes keyboard input to change snake direction and handle quit events.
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
        
        # Check if snake ate the food
        if Collision.check_food_collision(self.snake.get_head(), self.food.get_position()):
            self.snake.grow()
            self.food.generate_food()
        
        # Check if snake collided with itself
        if Collision.check_self_collision(self.snake.get_segments()):
            self.running = False
    
    def draw(self) -> None:
        """
        Draw all game elements to the screen.
        
        Renders the snake, food, and updates the display.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_segments():
            pygame.draw.rect(self.screen, (0, 255, 0), segment)
        
        # Draw food
        pygame.draw.rect(self.screen, (255, 0, 0), self.food.get_position())
        
        # Update display
        pygame.display.flip()
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Controls the flow of the game, handling events, updating state,
        and rendering graphics until the game ends.
        
        Returns:
            Optional[str]: Game result status or None if game exits normally.
        """
        while self.running:
            self.handle_events()
            self.update()
            self.draw()
            self.clock.tick(self.game_speed)
        
        # Clean up
        pygame.quit()
        return None