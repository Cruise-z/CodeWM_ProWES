"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that manages the game lifecycle and interactions.
    
    This class handles the game loop, user input, and coordination between
    the snake, food, and collision detection components.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20), 
                 initial_snake_position: Tuple[int, int] = (100, 100)):
        """
        Initialize the game with specified parameters.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            initial_snake_position: The starting position of the snake's head
        """
        self._grid_size = grid_size
        self._snake = Snake(initial_snake_position)
        self._food = Food(grid_size)
        self._collision = Collision(grid_size)
        self._game_over = False
        
    def _handle_input(self) -> None:
        """
        Handle user input for controlling the snake.
        
        This method processes keyboard events to change the snake's direction.
        """
        keys = pygame.key.get_pressed()
        
        # Determine new direction based on pressed keys
        if keys[pygame.K_UP]:
            self._snake.change_direction((0, -1))
        elif keys[pygame.K_DOWN]:
            self._snake.change_direction((0, 1))
        elif keys[pygame.K_LEFT]:
            self._snake.change_direction((-1, 0))
        elif keys[pygame.K_RIGHT]:
            self._snake.change_direction((1, 0))
            
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision checking, and food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if (self._collision.check_boundary_collision(self._snake) or
            self._collision.check_self_collision(self._snake)):
            self._game_over = True
            return
            
        # Check if snake ate food
        if self._collision.check_collision(self._snake, self._food):
            self._snake.grow()
            self._food.generate_food()
            
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game window, handles events, updates game state,
        and renders the game until the user closes the window or the game ends.
        """
        # Initialize pygame display
        screen_width = self._grid_size[0] * 20  # 20 pixels per grid cell
        screen_height = self._grid_size[1] * 20
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Game clock for consistent frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Render everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw snake
            for segment in self._snake.get_segments():
                pygame.draw.rect(
                    screen,
                    (0, 255, 0),  # Green color
                    pygame.Rect(segment[0] * 20, segment[1] * 20, 20, 20)
                )
                
            # Draw food
            food_pos = self._food.get_position()
            pygame.draw.rect(
                screen,
                (255, 0, 0),  # Red color
                pygame.Rect(food_pos[0] * 20, food_pos[1] * 20, 20, 20)
            )
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(10)  # 10 FPS
            
        # Clean up
        pygame.display.quit()
        
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game has ended, False otherwise
        """
        return self._game_over
        
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake.reset()
        self._food.reset()
        self._game_over = False