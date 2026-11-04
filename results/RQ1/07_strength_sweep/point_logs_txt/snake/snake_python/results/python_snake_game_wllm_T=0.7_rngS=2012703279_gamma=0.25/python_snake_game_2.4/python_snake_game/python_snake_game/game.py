"""
Game orchestration module for the Python Snake Game.

This module manages the overall game lifecycle, including initializing
game components, handling the game loop, processing user input, and
managing game state transitions.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the game lifecycle and manages game state.
    
    This class coordinates between the snake, food, and collision detection
    systems to create a complete game experience.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20), 
                 initial_snake_position: Tuple[int, int] = (100, 100)):
        """
        Initialize the game with specified grid size and snake start position.
        
        Args:
            grid_size: Dimensions of the game grid as (width, height)
            initial_snake_position: Starting position of the snake's head
        """
        self._grid_size = grid_size
        self._snake = Snake(initial_snake_position)
        self._food = Food(grid_size)
        self._collision = Collision(grid_size)
        self._game_over = False
        self._score = 0

    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score as integer
        """
        return self._score

    def _handle_input(self) -> None:
        """
        Process user input for controlling the snake.
        
        Handles keyboard input to change snake direction.
        """
        keys = pygame.key.get_pressed()
        current_direction = self._snake.direction
        
        # Determine new direction based on pressed keys
        new_direction = current_direction
        if keys[pygame.K_UP]:
            new_direction = (0, -1)
        elif keys[pygame.K_DOWN]:
            new_direction = (0, 1)
        elif keys[pygame.K_LEFT]:
            new_direction = (-1, 0)
        elif keys[pygame.K_RIGHT]:
            new_direction = (1, 0)
            
        # Update direction if it's a valid change
        self._snake.change_direction(new_direction)

    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
            
        # Check for wall collision
        if self._collision.check_wall_collision(self._snake.head):
            self._game_over = True
            
        # Check for self collision
        if self._collision.check_self_collision(self._snake):
            self._game_over = True

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the display, and runs the game until
        game over condition is met.
        
        Returns:
            String indicating game result ("game_over" or "quit")
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        cell_size = 20
        screen_width = self._grid_size[0] * cell_size
        screen_height = self._grid_size[1] * cell_size
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for consistent frame rate
        clock = pygame.time.Clock()
        
        # Game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw snake
            for segment in self._snake.segments:
                pygame.draw.rect(
                    screen,
                    (0, 255, 0),  # Green color
                    pygame.Rect(
                        segment[0] * cell_size,
                        segment[1] * cell_size,
                        cell_size,
                        cell_size
                    )
                )
                
            # Draw food
            pygame.draw.rect(
                screen,
                (255, 0, 0),  # Red color
                pygame.Rect(
                    self._food.position[0] * cell_size,
                    self._food.position[1] * cell_size,
                    cell_size,
                    cell_size
                )
            )
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(10)  # 10 frames per second
            
        # Clean up
        pygame.quit()
        
        return "game_over" if self._game_over else "quit"