"""
Game orchestration module for the Snake Game.

This module implements the main game loop and handles the coordination
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game.
    
    This class manages the game state, controls the game loop,
    and coordinates interactions between game components.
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
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Initialize Pygame display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Snake Game")
        
        # Initialize game components
        initial_snake_pos = (screen_width // 2, screen_height // 2)
        self.snake = Snake(initial_snake_pos, segment_size)
        self.food = Food(screen_width, screen_height, segment_size)
        self.collision = Collision()
        
        # Game state
        self.running = False
        self.score = 0
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string describing the game outcome
        """
        self.running = True
        clock = pygame.time.Clock()
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle direction changes
                    if event.key == pygame.K_UP:
                        self.snake.change_direction(pygame.K_UP)
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction(pygame.K_DOWN)
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction(pygame.K_LEFT)
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction(pygame.K_RIGHT)
            
            # Update game state
            self.snake.move()
            
            # Check for food collision
            if self.collision.check_food_collision(self.snake, self.food):
                self.snake.grow()
                self.food.generate_food()
                self.score += 10
            
            # Check for boundary collision
            if self.collision.check_boundary_collision(self.snake, self.screen_width, self.screen_height):
                self.running = False
                return "Game Over: Hit boundary"
            
            # Check for self collision
            if self.collision.check_self_collision(self.snake):
                self.running = False
                return "Game Over: Self collision"
            
            # Draw everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            self.draw_snake()
            self.draw_food()
            pygame.display.flip()
            
            # Control game speed
            clock.tick(10)  # Adjust speed here (frames per second)
            
        return "Game Ended"
    
    def draw_snake(self) -> None:
        """Draw the snake on the screen."""
        for segment in self.snake.get_all_segments():
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
    
    def draw_food(self) -> None:
        """Draw the food on the screen."""
        food_pos = self.food.get_position()
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )