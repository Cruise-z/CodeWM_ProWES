"""
Game orchestration module for the Snake Game.

This module implements the main game loop and coordinates
the interaction between the snake, food, and collision detection.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the main game loop and manages game state.
    
    This class handles the game lifecycle, including initialization,
    event processing, game updates, and rendering.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with specified screen dimensions.
        
        Args:
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            segment_size: The width and height of each snake segment
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Initialize game components
        self.snake = Snake(segment_size=segment_size)
        self.food = Food(grid_width=screen_width // segment_size,
                        grid_height=screen_height // segment_size,
                        segment_size=segment_size,
                        screen_width=screen_width,
                        screen_height=screen_height)
        self.collision = Collision(screen_width=screen_width,
                                  screen_height=screen_height,
                                  segment_size=segment_size)
        
        # Initialize Pygame display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Snake Game")
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        
        # Generate initial food
        self.food.generate_food()
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Handles events, updates game state, and renders the display.
        
        Returns:
            A string describing the game outcome
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
        
        return "Game ended normally"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for controlling the snake.
        
        Args:
            key: The pressed key code
        """
        if key == pygame.K_UP:
            self.snake.change_direction((0, -1))
        elif key == pygame.K_DOWN:
            self.snake.change_direction((0, 1))
        elif key == pygame.K_LEFT:
            self.snake.change_direction((-1, 0))
        elif key == pygame.K_RIGHT:
            self.snake.change_direction((1, 0))
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        if (self.collision.check_wall_collision(self.snake) or
            self.collision.check_self_collision(self.snake)):
            self.running = False
            return
        
        # Check if snake ate food
        if self.collision.check_food_collision(self.snake, self.food):
            self.snake.grow()
            self.food.mark_as_eaten()
            self.food.generate_food()
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_all_segments():
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw food
        if not self.food.is_consumed():
            food_pos = self.food.get_position()
            pygame.draw.rect(
                self.screen,
                (255, 0, 0),
                pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
            )
        
        # Update display
        pygame.display.flip()