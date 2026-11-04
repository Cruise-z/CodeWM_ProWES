"""
Game orchestration module for the Snake Game.

This module implements the main game loop and manages the overall game state,
including snake movement, food generation, and collision detection.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the main game loop and manages game state.
    
    This class handles the game's main loop, processes user input,
    updates game objects, and determines game outcomes.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15) -> None:
        """
        Initialize the Game with specified grid dimensions.
        
        Args:
            grid_width: The width of the game grid in cells
            grid_height: The height of the game grid in cells
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._game_over = False
        self._score = 0
        
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The player's current score
        """
        return self._score
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string describing the game outcome
        """
        # Initialize pygame display
        pygame.display.set_mode((self._grid_width * 20, self._grid_height * 20))
        pygame.display.set_caption("Snake Game")
        
        # Set up game clock
        clock = pygame.time.Clock()
        
        # Main game loop
        while not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._game_over = True
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Draw everything
            self._draw()
            
            # Control game speed
            clock.tick(10)
        
        return "Game Over"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for changing snake direction.
        
        Args:
            key: The pygame key code pressed
        """
        if key == pygame.K_UP:
            self._snake.change_direction((0, -1))
        elif key == pygame.K_DOWN:
            self._snake.change_direction((0, 1))
        elif key == pygame.K_LEFT:
            self._snake.change_direction((-1, 0))
        elif key == pygame.K_RIGHT:
            self._snake.change_direction((1, 0))
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This method moves the snake, checks for collisions, and handles
        food consumption.
        """
        if self._game_over:
            return
        
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if (Collision.check_collision_with_walls(self._snake, self._grid_width, self._grid_height) or
            Collision.check_collision_with_self(self._snake)):
            self._game_over = True
            return
        
        # Check if snake ate food
        if Collision.check_collision_with_food(self._snake, self._food):
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
    
    def _draw(self) -> None:
        """
        Draw the current game state to the screen.
        
        This method clears the screen, draws the snake and food, and updates
        the display.
        """
        # Clear screen
        pygame.display.get_surface().fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                pygame.display.get_surface(),
                (0, 255, 0),
                pygame.Rect(segment[0] * 20, segment[1] * 20, 20, 20)
            )
        
        # Draw food
        pygame.draw.rect(
            pygame.display.get_surface(),
            (255, 0, 0),
            pygame.Rect(self._food.position[0] * 20, self._food.position[1] * 20, 20, 20)
        )
        
        # Update display
        pygame.display.flip()