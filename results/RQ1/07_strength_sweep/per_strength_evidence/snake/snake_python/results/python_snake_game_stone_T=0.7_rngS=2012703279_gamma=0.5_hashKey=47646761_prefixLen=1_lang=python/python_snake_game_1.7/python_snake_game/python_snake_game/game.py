"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game mechanics.
    
    This class manages the game state, updates game objects, and handles
    the main game loop.
    """
    
    def __init__(self, screen_width: int = 640, screen_height: int = 480, 
                 cell_size: int = 10):
        """
        Initialize the game with specified screen dimensions and cell size.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            cell_size: Size of each grid cell in pixels
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._cell_size = cell_size
        
        # Initialize game objects
        self._snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2)
        )
        self._food = Food(screen_width, screen_height, cell_size)
        self._collision = Collision(screen_width, screen_height, cell_size)
        
        # Game state
        self._score = 0
        self._game_over = False
        
        # Pygame setup
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        self._clock = pygame.time.Clock()
        
        # Game speed (frames per second)
        self._fps = 10
    
    def _handle_events(self) -> None:
        """
        Handle pygame events including keyboard input for direction changes.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                # Change snake direction based on key press
                if event.key == pygame.K_UP:
                    self._snake.change_direction("UP")
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction("DOWN")
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction("LEFT")
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction("RIGHT")
    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checking.
        """
        if self._game_over:
            return
        
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.consume()
            self._food.generate_food()
            self._score += 10
        
        # Check for collisions
        if (self._collision.check_wall_collision(self._snake) or
            self._collision.check_self_collision(self._snake)):
            self._game_over = True
    
    def _draw_game_objects(self) -> None:
        """
        Draw all game objects on the screen.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._cell_size, self._cell_size)
            )
        
        # Draw food
        if not self._food.is_eaten:
            pygame.draw.rect(
                self._screen,
                (255, 0, 0),  # Red color
                pygame.Rect(
                    self._food.position[0],
                    self._food.position[1],
                    self._cell_size,
                    self._cell_size
                )
            )
        
        # Update display
        pygame.display.flip()
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            String indicating the game result ("game_over" or "quit")
        """
        running = True
        
        while running and not self._game_over:
            # Handle events
            self._handle_events()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game_objects()
            
            # Control game speed
            self._clock.tick(self._fps)
            
            # Check for quit event
            if self._game_over:
                running = False
        
        # Return game result
        if self._game_over:
            return "game_over"
        else:
            return "quit"
    
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score as an integer
        """
        return self._score