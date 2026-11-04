"""
Game orchestration module for the Snake game.

This module contains the Game class which orchestrates the game lifecycle,
managing the snake, food, and collision detection.
"""

import pygame
from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the Snake game lifecycle.
    
    This class manages the game state, including snake movement, food generation,
    collision detection, and game over conditions.
    """
    
    def __init__(self, width: int = 20, height: int = 20):
        """
        Initialize the Game with specified dimensions.
        
        Args:
            width: Width of the game grid (default: 20).
            height: Height of the game grid (default: 20).
        """
        self._width = width
        self._height = height
        self._snake = Snake()
        self._food = Food(width, height)
        self._score = 0
        self._game_over = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        screen = pygame.display.set_mode((self._width * 20, self._height * 20))
        pygame.display.set_caption("Snake Game")
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle arrow key inputs for snake direction
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
            
            # Move the snake
            if not self._snake.move(self._width, self._height):
                self._game_over = True
                
            # Check for collisions
            if Collision.check_boundary_collision(self._snake, self._width, self._height):
                self._game_over = True
            elif Collision.check_self_collision(self._snake):
                self._game_over = True
            elif Collision.check_food_collision(self._snake, self._food):
                # Snake ate food
                self._snake.grow()
                self._score += 1
                self._food.regenerate_food(self._snake.segments)
                
            # Draw everything
            screen.fill((0, 0, 0))  # Fill screen with black
            
            # Draw snake
            for segment in self._snake.segments:
                pygame.draw.rect(
                    screen, 
                    (0, 255, 0), 
                    pygame.Rect(segment[0] * 20, segment[1] * 20, 20, 20)
                )
            
            # Draw food
            pygame.draw.rect(
                screen, 
                (255, 0, 0), 
                pygame.Rect(self._food.position[0] * 20, self._food.position[1] * 20, 20, 20)
            )
            
            # Update display
            pygame.display.flip()
            clock.tick(10)  # Control game speed
            
        # Clean up
        pygame.quit()
        
        return "success" if not self._game_over else "game_over"
        
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: Current score.
        """
        return self._score
        
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if game is over, False otherwise.
        """
        return self._game_over
        
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake.reset()
        self._food = Food(self._width, self._height)
        self._score = 0
        self._game_over = False