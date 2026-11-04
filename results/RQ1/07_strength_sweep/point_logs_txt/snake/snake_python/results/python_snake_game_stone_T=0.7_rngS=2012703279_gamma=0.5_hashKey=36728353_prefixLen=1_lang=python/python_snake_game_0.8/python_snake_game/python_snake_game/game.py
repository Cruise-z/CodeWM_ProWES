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
    Orchestrates the overall game flow and state management.
    
    This class manages the game loop, user input handling, and coordination
    between game entities like Snake, Food, and Collision detection.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15, cell_size: int = 30):
        """
        Initialize the game with specified grid dimensions and cell size.
        
        Args:
            grid_width: Number of cells horizontally in the game grid
            grid_height: Number of cells vertically in the game grid
            cell_size: Size of each cell in pixels
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
        
        # Initialize game components
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision()
        
        # Game state
        self._game_over = False
        self._score = 0
        
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score value
        """
        return self._score
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_over
    
    def _handle_input(self) -> None:
        """
        Handle keyboard input for changing snake direction.
        
        Processes pygame events to detect arrow key presses and update
        the snake's direction accordingly.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
                return
                
            if event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self._snake.change_direction("UP")
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction("DOWN")
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction("LEFT")
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction("RIGHT")
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the snake, checking for collisions,
        and handling food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if (
            self._collision.check_wall_collision(
                self._snake, 
                self._grid_width, 
                self._grid_height
            ) or 
            self._collision.check_self_collision(self._snake)
        ):
            self._game_over = True
            return
            
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the display, and runs the game loop
        until the game is over.
        
        Returns:
            None if successful, error message if failed
        """
        try:
            # Initialize pygame
            pygame.init()
            
            # Set up display
            screen_width = self._grid_width * self._cell_size
            screen_height = self._grid_height * self._cell_size
            screen = pygame.display.set_mode((screen_width, screen_height))
            pygame.display.set_caption("Python Snake Game")
            
            # Set up clock for consistent frame rate
            clock = pygame.time.Clock()
            
            # Main game loop
            while not self._game_over:
                # Handle input
                self._handle_input()
                
                # Update game state
                self._update_game_state()
                
                # Draw everything
                screen.fill((0, 0, 0))  # Clear screen with black
                
                # Draw snake
                for segment in self._snake.body:
                    pygame.draw.rect(
                        screen,
                        (0, 255, 0),  # Green color
                        (
                            segment[0] * self._cell_size,
                            segment[1] * self._cell_size,
                            self._cell_size,
                            self._cell_size
                        )
                    )
                
                # Draw food
                pygame.draw.rect(
                    screen,
                    (255, 0, 0),  # Red color
                    (
                        self._food.position[0] * self._cell_size,
                        self._food.position[1] * self._cell_size,
                        self._cell_size,
                        self._cell_size
                    )
                )
                
                # Update display
                pygame.display.flip()
                
                # Control game speed
                clock.tick(10)  # 10 FPS
                
            # Clean up
            pygame.quit()
            return None
            
        except Exception as e:
            # Clean up on error
            try:
                pygame.quit()
            except:
                pass
            return str(e)