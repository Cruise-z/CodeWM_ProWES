"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game lifecycle.
    
    This class manages the game state, updates game elements, and handles
    the main game loop execution.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20), 
                 initial_speed: int = 10) -> None:
        """
        Initialize the game with specified grid size and speed.
        
        Args:
            grid_size: Dimensions of the game grid (width, height)
            initial_speed: Initial game speed (frames per second)
        """
        self._grid_size = grid_size
        self._initial_speed = initial_speed
        
        # Initialize game components
        self._snake = Snake()
        self._food = Food(grid_size)
        self._collision = Collision(grid_size)
        
        # Game state variables
        self._score = 0
        self._game_over = False
        self._speed = initial_speed
        
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score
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
    
    def _update_snake(self) -> None:
        """
        Update the snake's position and handle growth.
        """
        self._snake.move()
    
    def _update_food(self) -> None:
        """
        Update food position when snake eats it.
        """
        # Check if snake ate the food
        snake_head = self._snake.head
        food_position = self._food.position
        
        if snake_head == food_position:
            # Grow the snake
            self._snake.grow()
            
            # Increase score
            self._score += 10
            
            # Generate new food
            self._food.generate_food(self._snake.segments)
    
    def _check_collisions(self) -> None:
        """
        Check for all types of collisions and update game state accordingly.
        """
        # Get current game state
        snake_head = self._snake.head
        snake_segments = self._snake.segments
        food_position = self._food.position
        
        # Check all collisions
        collision_results = self._collision.check_collision(
            snake_head, snake_segments, food_position
        )
        
        # Handle collisions
        if (collision_results["head_collision"] or 
            collision_results["boundary_collision"]):
            self._game_over = True
    
    def _handle_input(self) -> None:
        """
        Handle keyboard input for snake direction changes.
        """
        keys = pygame.key.get_pressed()
        
        # Define direction mappings
        direction_map = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change direction based on pressed key
        for key, direction in direction_map.items():
            if keys[key]:
                self._snake.change_direction(direction)
                break
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        This method initializes the game window, handles events, updates
        game state, and renders the game elements.
        
        Returns:
            String indicating game result ("game_over" or "quit")
        """
        # Initialize Pygame
        pygame.init()
        
        # Set up display
        cell_size = 20
        screen_width = self._grid_size[0] * cell_size
        screen_height = self._grid_size[1] * cell_size
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for frame rate control
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    return "quit"
            
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_snake()
            self._update_food()
            self._check_collisions()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw snake
            for segment in self._snake.segments:
                rect = pygame.Rect(
                    segment[0] * cell_size,
                    segment[1] * cell_size,
                    cell_size,
                    cell_size
                )
                pygame.draw.rect(screen, (0, 255, 0), rect)  # Green segments
            
            # Draw food
            food_rect = pygame.Rect(
                self._food.position[0] * cell_size,
                self._food.position[1] * cell_size,
                cell_size,
                cell_size
            )
            pygame.draw.rect(screen, (255, 0, 0), food_rect)  # Red food
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(self._speed)
        
        # Game over screen
        if self._game_over:
            font = pygame.font.Font(None, 36)
            text = font.render(f"Game Over! Score: {self._score}", True, (255, 255, 255))
            text_rect = text.get_rect(center=(screen_width//2, screen_height//2))
            screen.blit(text, text_rect)
            pygame.display.flip()
            
            # Wait for user to close the window
            waiting = True
            while waiting:
                for event in pygame.event.get():
                    if event.type == pygame.QUIT:
                        waiting = False
                        return "quit"
        
        pygame.quit()
        return "game_over"
    
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake.reset()
        self._food.generate_food(self._snake.segments)
        self._score = 0
        self._game_over = False
        self._speed = self._initial_speed