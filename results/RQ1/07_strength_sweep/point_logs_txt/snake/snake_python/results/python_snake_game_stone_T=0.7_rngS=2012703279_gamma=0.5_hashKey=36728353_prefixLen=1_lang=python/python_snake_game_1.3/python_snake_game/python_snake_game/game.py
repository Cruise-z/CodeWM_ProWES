"""
Game orchestration module for the Python Snake Game.

This module handles the overall game lifecycle, including initializing
game components, managing the game loop, and handling user input.
"""

import pygame
from typing import Optional, Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the game lifecycle and manages game components.
    
    This class handles the main game loop, user input processing,
    and coordination between the snake, food, and collision systems.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with specified grid dimensions.
        
        Args:
            grid_width: Width of the game grid in cells
            grid_height: Height of the game grid in cells
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision()
        self._game_over = False
        self._score = 0
        
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode(
            (grid_width * 20, grid_height * 20)
        )
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score as integer
        """
        return self._score
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop until game over.
        
        Returns:
            Optional[str]: Game status message or None if successful.
        """
        running = True
        
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_input(event.key)
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self._clock.tick(10)
        
        pygame.quit()
        return None
    
    def _handle_input(self, key: int) -> None:
        """
        Handle keyboard input for changing snake direction.
        
        Args:
            key: Pygame key code representing the pressed key
        """
        if key == pygame.K_UP:
            self._snake.change_direction("UP")
        elif key == pygame.K_DOWN:
            self._snake.change_direction("DOWN")
        elif key == pygame.K_LEFT:
            self._snake.change_direction("LEFT")
        elif key == pygame.K_RIGHT:
            self._snake.change_direction("RIGHT")
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the snake, checking for collisions,
        and handling food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if self._collision.check_collision(
            self._snake, 
            self._food, 
            (self._grid_width, self._grid_height)
        ):
            # Check if snake ate food
            if self._collision.check_snake_food_collision(
                self._snake, 
                self._food
            ):
                # Grow snake and generate new food
                self._snake.grow()
                self._food.generate_food()
                self._score += 10
            else:
                # Game over condition
                self._game_over = True
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.body:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),
                pygame.Rect(
                    segment[0] * 20, 
                    segment[1] * 20, 
                    20, 
                    20
                )
            )
        
        # Draw food
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),
            pygame.Rect(
                self._food.position[0] * 20, 
                self._food.position[1] * 20, 
                20, 
                20
            )
        )
        
        # Update display
        pygame.display.flip()