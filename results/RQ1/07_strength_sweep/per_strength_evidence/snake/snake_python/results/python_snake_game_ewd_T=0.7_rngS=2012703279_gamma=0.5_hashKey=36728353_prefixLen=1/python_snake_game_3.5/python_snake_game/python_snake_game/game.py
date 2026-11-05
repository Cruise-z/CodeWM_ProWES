"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, user input processing,
and coordination between game entities like Snake, Food, and Collision.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Python Snake Game.
    
    This class manages the game state, processes user input,
    updates game entities, and handles game events.
    """

    def __init__(self, screen_size: Tuple[int, int] = (800, 600)) -> None:
        """
        Initialize the game with a given screen size.
        
        Args:
            screen_size: A tuple (width, height) representing the game window size
        """
        self._screen_width, self._screen_height = screen_size
        self._grid_width = self._screen_width // 20
        self._grid_height = self._screen_height // 20
        
        # Initialize game entities
        self._snake = Snake()
        self._food = Food((self._grid_width, self._grid_height))
        self._collision = Collision()
        
        # Game state
        self._running = True
        self._score = 0
        
        # Setup pygame
        pygame.init()
        self._screen = pygame.display.set_mode(screen_size)
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method handles event processing, updating game state,
        rendering the game, and managing the game lifecycle.
        """
        while self._running:
            # Handle events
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
            self._clock.tick(10)  # 10 FPS
            
        pygame.quit()
    
    def _handle_keydown(self, key: int) -> None:
        """
        Process keyboard input for controlling the snake.
        
        Args:
            key: The pygame key constant representing the pressed key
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
        Update the game state.
        
        This includes moving the snake, checking for collisions,
        and handling food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if self._check_collisions():
            self._running = False
            return
            
        # Check if food was eaten
        if self._food.check_eaten(self._snake.segments):
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
    
    def _check_collisions(self) -> bool:
        """
        Check for all types of collisions.
        
        Returns:
            True if a collision occurred, False otherwise
        """
        # Check boundary collision
        if self._collision.check_snake_boundary_collision(
            self._snake.head, 
            (self._screen_width, self._screen_height)
        ):
            return True
            
        # Check self collision
        if self._collision.check_snake_self_collision(self._snake.segments):
            return True
            
        return False
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen, 
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], 20, 20)
            )
        
        # Draw food
        pygame.draw.rect(
            self._screen, 
            (255, 0, 0),  # Red color
            pygame.Rect(self._food.position[0], self._food.position[1], 20, 20)
        )
        
        # Update display
        pygame.display.flip()