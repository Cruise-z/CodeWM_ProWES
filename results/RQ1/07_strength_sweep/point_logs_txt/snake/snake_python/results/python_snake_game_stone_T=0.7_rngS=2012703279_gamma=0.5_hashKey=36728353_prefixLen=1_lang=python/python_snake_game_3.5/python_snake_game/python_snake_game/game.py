"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, user input processing,
and coordination between game entities.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the game lifecycle.
    
    This class manages the game state, processes user input,
    updates game entities, and handles game events.
    """

    def __init__(self, screen_size: Tuple[int, int] = (800, 600)) -> None:
        """
        Initialize the game with specified screen dimensions.
        
        Args:
            screen_size: A tuple (width, height) for the game window size
        """
        self._screen_width, self._screen_height = screen_size
        self._grid_size = (self._screen_width // 20, self._screen_height // 20)
        self._snake = Snake()
        self._food = Food(self._grid_size)
        self._clock = pygame.time.Clock()
        self._running = True
        self._score = 0
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the pygame display, processes events,
        updates game state, and renders the game until the player quits.
        """
        pygame.display.set_mode((self._screen_width, self._screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        while self._running:
            # Process events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self._clock.tick(10)
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for snake direction changes.
        
        Args:
            key: The pygame key constant pressed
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
        
        This includes moving the snake, checking for collisions,
        and handling food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_result = Collision.check_collision(
            self._snake, 
            self._food, 
            (self._screen_width, self._screen_height)
        )
        
        # Handle food eating
        if collision_result["food_eaten"]:
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
        
        # Handle collisions
        if collision_result["snake_collision"]:
            self._running = False
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        screen = pygame.display.get_surface()
        screen.fill((0, 0, 0))  # Clear screen with black
        
        # Draw food
        food_rect = pygame.Rect(
            self._food.position[0],
            self._food.position[1],
            20, 20
        )
        pygame.draw.rect(screen, (255, 0, 0), food_rect)  # Red food
        
        # Draw snake
        for segment in self._snake.segments:
            segment_rect = pygame.Rect(segment[0], segment[1], 20, 20)
            pygame.draw.rect(screen, (0, 255, 0), segment_rect)  # Green segments
        
        # Update display
        pygame.display.flip()