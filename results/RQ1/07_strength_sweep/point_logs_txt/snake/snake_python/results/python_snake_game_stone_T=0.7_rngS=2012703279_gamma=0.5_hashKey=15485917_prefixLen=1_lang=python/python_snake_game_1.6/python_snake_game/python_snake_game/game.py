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
    
    This class manages the game state, handles user input, updates
    game objects, and controls the game loop.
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
        
        # Initialize game objects
        initial_snake_pos = (screen_width // 2, screen_height // 2)
        self._snake = Snake(initial_snake_pos, segment_size)
        self._food = Food(segment_size)
        self._collision = Collision()
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Initialize Pygame display
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        self._clock = pygame.time.Clock()
        
        # Generate initial food
        self._food.generate_food((screen_width, screen_height), self._snake.segments)

    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score
        """
        return self._score

    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game loop, including event processing,
        updating game state, rendering, and managing game over conditions.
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
            self._clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()

    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for controlling the snake.
        
        Args:
            key: The pressed key code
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
        
        This method moves the snake, checks for collisions,
        and handles food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if self._collision.check_collision(self._snake, self._food, 
                                          (self._screen_width, self._screen_height)):
            # Check if snake ate food
            if self._snake.head == self._food.position:
                # Grow the snake and increase score
                self._snake.grow()
                self._score += 10
                
                # Generate new food
                self._food.generate_food((self._screen_width, self._screen_height), 
                                       self._snake.segments)
            else:
                # Game over condition (collision with self or boundaries)
                self._game_over = True

    def _render(self) -> None:
        """
        Render the current game state to the screen.
        
        This method draws the snake, food, and score onto the game window.
        """
        # Fill screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(self._screen, (0, 255, 0),
                           pygame.Rect(segment[0], segment[1], 
                                     self._segment_size, self._segment_size))
        
        # Draw food
        pygame.draw.rect(self._screen, (255, 0, 0),
                       pygame.Rect(self._food.position[0], self._food.position[1],
                                 self._segment_size, self._segment_size))
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()