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
    and controls the main game loop.
    """

    def __init__(self, window_width: int = 800, window_height: int = 600, 
                 segment_size: int = 20) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            window_width: The width of the game window in pixels
            window_height: The height of the game window in pixels
            segment_size: The size of each snake segment in pixels
        """
        self._window_width = window_width
        self._window_height = window_height
        self._segment_size = segment_size
        
        # Initialize game objects
        initial_snake_pos = (window_width // 2, window_height // 2)
        self._snake = Snake(initial_snake_pos, segment_size)
        self._food = Food(segment_size)
        self._collision = Collision()
        
        # Game state
        self._score = 0
        self._game_over = False
        
        # Initialize Pygame display
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode((window_width, window_height))
        self._clock = pygame.time.Clock()

    def _handle_input(self) -> None:
        """
        Handle user input for controlling the snake.
        
        Processes keyboard events to change the snake's direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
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
        
        This includes moving the snake, checking collisions, and handling
        food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        # Check boundary collision
        if self._collision.check_snake_boundary_collision(
            self._snake, 
            (self._window_width, self._window_height)
        ):
            self._game_over = True
            
        # Check self collision
        if self._collision.check_snake_self_collision(self._snake):
            self._game_over = True
            
        # Check food collision
        if self._collision.check_snake_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            
            # Increase score
            self._score += 10
            
            # Generate new food
            self._food.generate_food(
                (self._window_width, self._window_height),
                self._snake.segments
            )

    def _draw_game_objects(self) -> None:
        """
        Draw all game objects to the screen.
        
        Renders the snake, food, and score onto the game window.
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
        
        # Update display
        pygame.display.flip()

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the flow of the game including input handling, game state
        updates, and rendering.
        
        Returns:
            A string indicating the game result ("game_over" or "quit")
        """
        running = True
        
        # Generate initial food
        self._food.generate_food(
            (self._window_width, self._window_height),
            self._snake.segments
        )
        
        while running and not self._game_over:
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game_objects()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
            # Check if user wants to quit
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    
        # Display game over message
        if self._game_over:
            font = pygame.font.Font(None, 72)
            game_over_text = font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._window_width//2, self._window_height//2))
            self._screen.blit(game_over_text, text_rect)
            pygame.display.flip()
            
            # Wait a bit before quitting
            pygame.time.wait(2000)
            
        return "game_over" if self._game_over else "quit"