"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game loop and manages game state."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15, 
                 cell_size: int = 30, initial_speed: int = 100):
        """
        Initialize the game with specified parameters.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
            cell_size: Size of each cell in pixels.
            initial_speed: Initial game speed in milliseconds per move.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
        self._initial_speed = initial_speed
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision()
        
        # Game state
        self._score = 0
        self._game_over = False
        self._speed = initial_speed
        self._last_move_time = 0
        
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score as integer.
        """
        return self._score
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise.
        """
        return self._game_over
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            String indicating the result of the game execution.
        """
        # Initialize pygame
        pygame.init()
        
        # Create display surface
        screen_width = self._grid_width * self._cell_size
        screen_height = self._grid_height * self._cell_size
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Create clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running and not self._game_over:
            current_time = pygame.time.get_ticks()
            
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state at regular intervals
            if current_time - self._last_move_time > self._speed:
                self._update_game_state()
                self._last_move_time = current_time
            
            # Draw everything
            self._draw(screen)
            
            # Control frame rate
            clock.tick(60)
        
        # Clean up
        pygame.quit()
        
        return "success" if not self._game_over else "game_over"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for snake direction changes.
        
        Args:
            key: The pressed key code.
        """
        # Map keys to directions
        key_directions = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change direction if valid key pressed
        if key in key_directions:
            self._snake.change_direction(key_directions[key])
    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checking.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_result = self._collision.check_collision(
            self._snake, 
            self._food, 
            self._grid_width, 
            self._grid_height
        )
        
        # Handle collision results
        if collision_result["collided"]:
            if collision_result["type"] == "wall" or collision_result["type"] == "self":
                self._game_over = True
            elif collision_result["type"] == "food":
                # Snake ate food
                self._snake.grow()
                self._food.generate_food()
                self._score += 1
                
                # Increase speed slightly with each food eaten
                self._speed = max(50, self._initial_speed - self._score * 2)
    
    def _draw(self, screen) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on.
        """
        # Fill screen with black
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            x, y = segment
            rect = pygame.Rect(x * self._cell_size, y * self._cell_size, 
                              self._cell_size, self._cell_size)
            pygame.draw.rect(screen, (0, 255, 0), rect)
        
        # Draw food
        food_x, food_y = self._food.position
        food_rect = pygame.Rect(food_x * self._cell_size, food_y * self._cell_size, 
                               self._cell_size, self._cell_size)
        pygame.draw.rect(screen, (255, 0, 0), food_rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()