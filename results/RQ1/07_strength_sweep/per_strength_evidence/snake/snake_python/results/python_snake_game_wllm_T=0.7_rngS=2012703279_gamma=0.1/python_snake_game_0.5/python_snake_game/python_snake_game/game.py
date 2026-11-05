"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Optional, Tuple
from .snake import Snake, Direction
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game logic.
    
    This class manages the game state, including the snake, food, and
    collision detection, and controls the game loop.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15, cell_size: int = 30):
        """
        Initialize the game with default parameters.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
            cell_size: Size of each cell in pixels.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
        
        # Initialize game objects
        initial_snake_position = [(grid_width // 2, grid_height // 2)]
        self._snake = Snake(initial_snake_position)
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        
        # Game state
        self._game_over = False
        self._score = 0
        
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if successful.
        """
        # Initialize pygame
        pygame.init()
        
        # Create game window
        screen_width = self._grid_width * self._cell_size
        screen_height = self._grid_height * self._cell_size
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for consistent frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle direction changes
                    if event.key == pygame.K_UP:
                        self._snake.change_direction(Direction.UP)
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction(Direction.DOWN)
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction(Direction.LEFT)
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction(Direction.RIGHT)
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game(screen)
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up pygame resources
        pygame.quit()
        
        # Return game result
        return None if not self._game_over else "Game Over"
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision checking, and food consumption.
        """
        if self._game_over:
            return
        
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if self._collision.check_collision(self._snake, self._food):
            # Handle collision (game over or food eaten)
            if self._collision.check_wall_collision(self._snake) or \
               self._collision.check_self_collision(self._snake):
                # Game over conditions
                self._game_over = True
            elif self._collision.check_food_collision(self._snake, self._food):
                # Snake ate food
                self._snake.grow()
                self._score += 1
                self._food.generate_food()
    
    def _draw_game(self, screen) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on.
        """
        # Fill screen with background color
        screen.fill((0, 0, 0))  # Black background
        
        # Draw snake
        for segment in self._snake.body:
            x, y = segment
            rect = pygame.Rect(x * self._cell_size, y * self._cell_size, 
                             self._cell_size, self._cell_size)
            pygame.draw.rect(screen, (0, 255, 0), rect)  # Green snake segments
        
        # Draw food
        food_x, food_y = self._food.position
        food_rect = pygame.Rect(food_x * self._cell_size, food_y * self._cell_size,
                              self._cell_size, self._cell_size)
        pygame.draw.rect(screen, (255, 0, 0), food_rect)  # Red food
        
        # Update display
        pygame.display.flip()
    
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Integer representing the current score.
        """
        return self._score
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            Boolean indicating whether the game has ended.
        """
        return self._game_over