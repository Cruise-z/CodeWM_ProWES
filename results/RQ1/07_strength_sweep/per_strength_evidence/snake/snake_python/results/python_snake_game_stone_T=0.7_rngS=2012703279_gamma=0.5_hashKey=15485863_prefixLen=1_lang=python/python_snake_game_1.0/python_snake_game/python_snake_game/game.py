"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Optional, Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game.
    
    This class manages the game state, handles user input, updates game objects,
    and determines game over conditions.
    """
    
    def __init__(
        self,
        grid_width: int = 20,
        grid_height: int = 15,
        cell_size: int = 30,
        initial_speed: int = 100
    ):
        """
        Initialize the game with default settings.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
            cell_size: Size of each cell in pixels.
            initial_speed: Initial game speed in milliseconds per move.
        """
        # Game configuration
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
        self._initial_speed = initial_speed
        
        # Game objects
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision()
        
        # Game state
        self._game_over = False
        self._score = 0
        self._speed = initial_speed
        
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score value.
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
    
    def _handle_input(self) -> None:
        """
        Handle keyboard input for snake direction changes.
        
        This method processes pygame events to change the snake's direction
        based on arrow key presses.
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
        
        This method moves the snake, checks for collisions, and handles
        food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if self._collision.check_game_over(self._snake, self._grid_width, self._grid_height):
            self._game_over = True
            return
            
        # Check if food was eaten
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            
            # Increase score
            self._score += 10
            
            # Generate new food
            self._food.generate_food()
            
            # Increase speed slightly
            self._speed = max(50, self._speed - 2)
    
    def _draw_game(self, screen: pygame.Surface) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on.
        """
        # Fill the screen with black background
        screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.body:
            rect = pygame.Rect(
                segment[0] * self._cell_size,
                segment[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(screen, (0, 255, 0), rect)
            pygame.draw.rect(screen, (0, 200, 0), rect, 1)
        
        # Draw the food
        food_rect = pygame.Rect(
            self._food.position[0] * self._cell_size,
            self._food.position[1] * self._cell_size,
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(screen, (255, 0, 0), food_rect)
        pygame.draw.rect(screen, (200, 0, 0), food_rect, 1)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._grid_width * self._cell_size // 2, 
                                                       self._grid_height * self._cell_size // 2))
            screen.blit(game_over_text, text_rect)
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if successful.
        """
        # Initialize pygame
        pygame.init()
        
        # Create the display window
        screen = pygame.display.set_mode(
            (self._grid_width * self._cell_size, self._grid_height * self._cell_size)
        )
        pygame.display.set_caption("Python Snake Game")
        
        # Create clock for controlling game speed
        clock = pygame.time.Clock()
        
        # Main game loop
        while not self._game_over:
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game(screen)
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(1000 / self._speed)
        
        # Clean up pygame
        pygame.quit()
        
        return None