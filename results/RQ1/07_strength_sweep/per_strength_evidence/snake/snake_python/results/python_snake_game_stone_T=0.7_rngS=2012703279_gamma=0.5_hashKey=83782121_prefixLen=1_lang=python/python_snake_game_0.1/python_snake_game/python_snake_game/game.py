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
    
    This class manages the game state, handles user input, updates game objects,
    and controls the game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20, initial_speed: int = 10) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment in pixels
            initial_speed: Initial speed of the game (frames per second)
        """
        # Game configuration
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = segment_size
        self._initial_speed = initial_speed
        
        # Game objects
        self._snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            segment_size=segment_size
        )
        self._food = Food(segment_size=segment_size)
        self._collision = Collision()
        
        # Game state
        self._score = 0
        self._game_over = False
        self._running = False
        
        # Pygame setup
        pygame.init()
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()

    def _handle_events(self) -> None:
        """
        Handle pygame events including keyboard input and window closing.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._running = False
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
        Update the game state for one frame.
        
        This includes moving the snake, checking for collisions,
        and handling food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        # Check boundary collision
        if self._collision.check_snake_boundary_collision(
            self._snake, 
            (self._screen_width, self._screen_height)
        ):
            self._game_over = True
            return
            
        # Check self collision
        if self._collision.check_snake_self_collision(self._snake):
            self._game_over = True
            return
            
        # Check food collision
        if self._collision.check_snake_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            
            # Increase score
            self._score += 10
            
            # Generate new food
            self._food.generate_food(
                (self._screen_width, self._screen_height),
                self._snake.segments
            )

    def _draw_game_objects(self) -> None:
        """
        Draw all game objects to the screen.
        """
        # Fill the screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
            )
            
        # Draw food if generated
        if self._food.is_generated():
            pygame.draw.rect(
                self._screen,
                (255, 0, 0),  # Red color
                pygame.Rect(
                    self._food.position[0],
                    self._food.position[1],
                    self._segment_size,
                    self._segment_size
                )
            )
            
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._screen_width//2, self._screen_height//2))
            self._screen.blit(game_over_text, text_rect)
            
        # Update display
        pygame.display.flip()

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the result of the game ('quit' or 'game_over')
        """
        self._running = True
        self._game_over = False
        self._score = 0
        
        # Generate initial food
        self._food.generate_food(
            (self._screen_width, self._screen_height),
            self._snake.segments
        )
        
        # Main game loop
        while self._running:
            # Handle events
            self._handle_events()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game_objects()
            
            # Control game speed
            self._clock.tick(self._initial_speed)
            
        # Clean up
        pygame.quit()
        
        # Return appropriate status
        if self._game_over:
            return "game_over"
        else:
            return "quit"