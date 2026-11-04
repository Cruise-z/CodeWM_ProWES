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
    Main game class that orchestrates the Snake game lifecycle.
    
    This class manages the game state, handles user input, updates game
    objects, and renders the game screen.
    """

    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 segment_size: int = 20,
                 initial_speed: int = 10) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment and food item in pixels
            initial_speed: Initial game speed (frames per second)
        """
        # Game configuration
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = segment_size
        self._initial_speed = initial_speed
        
        # Game objects
        self._snake = Snake((screen_width // 2, screen_height // 2), segment_size)
        self._food = Food(
            screen_width // segment_size,
            screen_height // segment_size,
            segment_size
        )
        
        # Game state
        self._score = 0
        self._game_over = False
        self._speed = initial_speed
        
        # Pygame setup
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        self._clock = pygame.time.Clock()
        
        # Generate initial food
        self._food.generate_food(self._snake.segments)

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Handles user input, updates game state, and renders the game screen.
        Continues until the game is over.
        
        Returns:
            A string indicating the game result ("game_over" or "quit")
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
            
            # Render everything
            self._render()
            
            # Control game speed
            self._clock.tick(self._speed)
        
        # Clean up
        pygame.display.quit()
        pygame.quit()
        
        return "game_over" if self._game_over else "quit"

    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for snake direction changes.
        
        Args:
            key: The pressed key code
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

    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        snake_rect = self._snake.get_rect()
        food_rect = self._food.get_rect()
        
        # Check wall collision
        if Collision.check_snake_wall_collision(
            snake_rect, 
            self._screen_width, 
            self._screen_height
        ):
            self._game_over = True
            return
        
        # Check self collision
        if self._snake.collides_with_self():
            self._game_over = True
            return
        
        # Check food collision
        if Collision.check_snake_food_collision(snake_rect, food_rect):
            # Consume food
            self._food.consume()
            
            # Grow snake
            self._snake.grow()
            
            # Increase score
            self._score += 10
            
            # Generate new food
            self._food.generate_food(self._snake.segments)
            
            # Increase speed slightly
            self._speed = min(self._speed + 0.2, 20)

    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            rect = pygame.Rect(segment[0], segment[1], 
                              self._segment_size, self._segment_size)
            pygame.draw.rect(self._screen, (0, 255, 0), rect)
        
        # Draw food
        if not self._food.is_eaten():
            food_rect = self._food.get_rect()
            pygame.draw.rect(self._screen, (255, 0, 0), food_rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()