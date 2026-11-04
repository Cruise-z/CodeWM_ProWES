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
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method initializes pygame, handles the game loop, processes events,
        updates game state, and renders the game display.
        """
        # Initialize pygame display
        screen = pygame.display.set_mode(
            (self._grid_width * 20, self._grid_height * 20)
        )
        pygame.display.set_caption("Snake Game")
        clock = pygame.time.Clock()
        
        # Main game loop
        while not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._game_over = True
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state if not game over
            if not self._game_over:
                self._update_game_state()
            
            # Render the game
            self._render(screen)
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Cleanup
        pygame.quit()
    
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
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method moves the snake, checks for collisions, and handles food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if (Collision.check_wall_collision(
                self._snake, self._grid_width, self._grid_height
            ) or 
            Collision.check_self_collision(self._snake)):
            self._game_over = True
            return
        
        # Check if snake ate food
        if Collision.check_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            
            # Generate new food
            self._food.generate_food()
    
    def _render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: The pygame surface to draw on
        """
        # Clear screen
        screen.fill((0, 0, 0))  # Black background
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                (
                    segment[0] * 20, 
                    segment[1] * 20, 
                    20, 
                    20
                )
            )
        
        # Draw food
        food_pos = self._food.position
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            (
                food_pos[0] * 20, 
                food_pos[1] * 20, 
                20, 
                20
            )
        )
        
        # Update display
        pygame.display.flip()