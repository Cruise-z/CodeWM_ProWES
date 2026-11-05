"""
Game orchestration module for the Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Optional, Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the main game loop and manages game state.
    
    This class handles the coordination between the snake, food, and collision
    systems to create a complete snake game experience.
    """
    
    def __init__(self, 
                 grid_width: int = 20, 
                 grid_height: int = 15,
                 cell_size: int = 20):
        """
        Initialize a new Game instance.
        
        Args:
            grid_width: The width of the game grid in cells.
            grid_height: The height of the game grid in cells.
            cell_size: The size of each grid cell in pixels.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
        
        # Initialize game components
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        
        # Initialize pygame
        pygame.init()
        
        # Set up display
        self._screen = pygame.display.set_mode(
            (grid_width * cell_size, grid_height * cell_size)
        )
        pygame.display.set_caption("Snake Game")
        self._clock = pygame.time.Clock()
        
        # Game state
        self._game_over = False
        self._score = 0
    
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score.
        """
        return self._score
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_over
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if game exits normally.
        """
        running = True
        
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # Adjust speed here (frames per second)
        
        pygame.quit()
        return "game_over" if self._game_over else None
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for changing snake direction.
        
        Args:
            key: The pressed key code.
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
        """
        if self._game_over:
            return
        
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_result = self._collision.check_collision(self._snake, self._food)
        
        # Handle collision results
        if collision_result == "self" or collision_result == "boundary":
            self._game_over = True
        elif collision_result == "food":
            # Snake ate food
            self._snake.grow()
            self._score += 1
            self._food.generate_food(self._snake.segments)
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Clear screen
        self._screen.fill((0, 0, 0))  # Black background
        
        # Draw snake
        for segment in self._snake.segments:
            rect = pygame.Rect(
                segment[0] * self._cell_size,
                segment[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(self._screen, (0, 255, 0), rect)  # Green snake
        
        # Draw food
        if not self._food.is_eaten:
            rect = pygame.Rect(
                self._food.position[0] * self._cell_size,
                self._food.position[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(self._screen, (255, 0, 0), rect)  # Red food
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()