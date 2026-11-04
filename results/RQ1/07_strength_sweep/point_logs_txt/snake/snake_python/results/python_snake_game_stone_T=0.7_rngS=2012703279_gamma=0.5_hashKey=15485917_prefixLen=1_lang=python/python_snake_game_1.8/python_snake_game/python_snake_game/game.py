"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game logic.
    
    This class manages the game state, including the snake, food,
    and handles the main game loop and event processing.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The size of each snake segment in pixels
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = segment_size
        
        # Initialize game components
        self._snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            segment_size=segment_size
        )
        self._food = Food(segment_size=segment_size)
        self._collision = Collision()
        
        # Game state
        self._game_over = False
        self._score = 0

    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score
        """
        return self._score

    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over

    def _handle_events(self) -> None:
        """
        Handle Pygame events such as keyboard input and window closing.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                # Handle arrow key inputs for snake direction
                if event.key == pygame.K_UP:
                    self._snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction((1, 0))

    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checking.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        bounds = (self._screen_width, self._screen_height)
        if self._collision.check_collision(self._snake, self._food, bounds):
            # Snake ate food
            self._snake.grow()
            self._score += 10
            self._food.generate_food(bounds, self._snake.segments)
        else:
            # Check if snake collided with itself or boundaries
            if self._snake.check_collision(bounds):
                self._game_over = True

    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the Pygame display and runs the game loop
        until the game is over.
        """
        # Initialize Pygame display
        pygame.display.set_caption("Python Snake Game")
        screen = pygame.display.set_mode((self._screen_width, self._screen_height))
        clock = pygame.time.Clock()
        
        # Generate initial food
        self._food.generate_food(
            (self._screen_width, self._screen_height),
            self._snake.segments
        )
        
        # Main game loop
        running = True
        while running and not self._game_over:
            self._handle_events()
            self._update_game_state()
            
            # Drawing
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw snake
            for segment in self._snake.segments:
                pygame.draw.rect(
                    screen,
                    (0, 255, 0),  # Green color
                    pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
                )
            
            # Draw food
            pygame.draw.rect(
                screen,
                (255, 0, 0),  # Red color
                pygame.Rect(self._food.position[0], self._food.position[1], 
                           self._segment_size, self._segment_size)
            )
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(10)  # 10 FPS
            
            # Check if window was closed
            if not pygame.display.get_init():
                running = False