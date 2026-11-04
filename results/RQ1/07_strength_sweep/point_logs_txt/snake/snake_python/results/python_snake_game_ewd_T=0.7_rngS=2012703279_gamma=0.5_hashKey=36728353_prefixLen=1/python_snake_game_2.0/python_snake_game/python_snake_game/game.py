"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle and orchestrates
the interaction between the snake, food, and collision detection.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game lifecycle.
    
    This class manages the game state, handles user input, updates game objects,
    and determines game outcomes.
    """
    
    def __init__(self, window_width: int = 800, 
                 window_height: int = 600,
                 grid_width: int = 40,
                 grid_height: int = 30,
                 segment_size: int = 20,
                 initial_speed: int = 10) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            window_width: Width of the game window in pixels
            window_height: Height of the game window in pixels
            grid_width: Number of columns in the game grid
            grid_height: Number of rows in the game grid
            segment_size: Size of each grid segment in pixels
            initial_speed: Initial game speed (frames per second)
        """
        # Game window setup
        self._window_width = window_width
        self._window_height = window_height
        
        # Game grid setup
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
        
        # Game state
        self._score = 0
        self._game_over = False
        self._speed = initial_speed
        
        # Initialize game objects
        self._snake = Snake(
            initial_position=(grid_width // 2 * segment_size, 
                            grid_height // 2 * segment_size),
            segment_size=segment_size
        )
        
        self._food = Food(
            grid_size=(grid_width, grid_height),
            segment_size=segment_size
        )
        
        self._collision = Collision(
            grid_size=(grid_width, grid_height),
            segment_size=segment_size
        )
        
        # Setup pygame window
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode((window_width, window_height))
        self._clock = pygame.time.Clock()
        
    def _handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        
        Processes keyboard events to update snake direction, 
        with prevention of 180-degree turns.
        """
        keys = pygame.key.get_pressed()
        current_direction = self._snake.get_direction()
        
        # Determine new direction based on key presses
        new_direction = current_direction  # Default to current direction
        
        if keys[pygame.K_UP] and current_direction != (0, 1):
            new_direction = (0, -1)
        elif keys[pygame.K_DOWN] and current_direction != (0, -1):
            new_direction = (0, 1)
        elif keys[pygame.K_LEFT] and current_direction != (1, 0):
            new_direction = (-1, 0)
        elif keys[pygame.K_RIGHT] and current_direction != (-1, 0):
            new_direction = (1, 0)
            
        # Update snake direction if changed
        if new_direction != current_direction:
            self._snake.change_direction(new_direction)
    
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
        
        # Get snake positions for collision checks
        snake_positions = self._snake.get_positions()
        snake_head = self._snake.get_head_position()
        food_position = self._food.get_position()
        
        # Check for boundary collision
        if self._collision.check_boundary_collision(snake_head):
            self._game_over = True
            return
            
        # Check for self collision
        if self._collision.check_self_collision(snake_positions):
            self._game_over = True
            return
            
        # Check for food collision
        if self._collision.check_food_collision(snake_head, food_position):
            # Grow snake and increase score
            self._snake.grow()
            self._score += 10
            
            # Generate new food position
            self._food.generate_food(snake_positions)
    
    def _draw_game_objects(self) -> None:
        """
        Draw all game objects on the screen.
        
        Renders the snake, food, and score display.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        snake_positions = self._snake.get_positions()
        for position in snake_positions:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(position[0], position[1], 
                          self._segment_size, self._segment_size)
            )
            
        # Draw food
        food_position = self._food.get_position()
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_position[0], food_position[1], 
                      self._segment_size, self._segment_size)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._window_width//2, 
                                                      self._window_height//2))
            self._screen.blit(game_over_text, text_rect)
            
        # Update display
        pygame.display.flip()
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the game execution flow including input handling,
        game state updates, and rendering.
        
        Returns:
            A string indicating the game result ("game_over" or "quit")
        """
        running = True
        
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        running = False
                        
            if not self._game_over:
                # Handle input and update game state
                self._handle_input()
                self._update_game_state()
                
            # Draw everything
            self._draw_game_objects()
            
            # Control game speed
            self._clock.tick(self._speed)
            
        return "game_over" if self._game_over else "quit"
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score as an integer
        """
        return self._score
        
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over