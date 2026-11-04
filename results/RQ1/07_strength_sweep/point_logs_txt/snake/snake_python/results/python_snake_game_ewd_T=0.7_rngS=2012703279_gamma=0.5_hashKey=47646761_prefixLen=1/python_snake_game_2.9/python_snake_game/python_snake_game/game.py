"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

import pygame
from typing import Tuple, Optional
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game.
    
    This class manages the game state, handles user input,
    updates game objects, and determines game outcomes.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with specified grid dimensions.
        
        Args:
            grid_width: Width of the game grid in cells
            grid_height: Height of the game grid in cells
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        self._game_over = False
        self._score = 0
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Handles game events, updates game state, and manages the game flow.
        
        Returns:
            str: Game status message indicating outcome
        """
        # Initialize pygame display
        screen_width = self._grid_width * 20
        screen_height = self._grid_height * 20
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Clock for controlling game speed
        clock = pygame.time.Clock()
        
        # Initial food placement
        self._food.generate_food(self._snake.get_segments())
        
        # Main game loop
        while not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._game_over = True
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state if not game over
            if not self._game_over:
                self._update_game_state()
            
            # Draw everything
            self._draw_game(screen)
            
            # Control game speed
            clock.tick(10)
        
        # Return game result
        return f"Game Over! Final Score: {self._score}"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input to control snake direction.
        
        Args:
            key: The pressed key code
        """
        # Define direction mappings
        direction_map = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Update snake direction if valid key pressed
        if key in direction_map:
            new_direction = direction_map[key]
            # Prevent 180-degree turns
            current_direction = self._snake._direction
            if (new_direction[0] != -current_direction[0] or 
                new_direction[1] != -current_direction[1]):
                self._snake.change_direction(new_direction)
    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checking.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if (self._collision.check_collision_with_wall(self._snake) or
            self._collision.check_collision_with_self(self._snake)):
            self._game_over = True
            return
        
        # Check for food collision
        if self._collision.check_collision_with_food(self._snake, self._food):
            # Grow snake and increase score
            self._snake.grow()
            self._score += 10
            
            # Generate new food position
            self._food.generate_food(self._snake.get_segments())
    
    def _draw_game(self, screen: pygame.Surface) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Fill screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.get_segments():
            x, y = segment
            pygame.draw.rect(
                screen, 
                (0, 255, 0), 
                pygame.Rect(x * 20, y * 20, 20, 20)
            )
        
        # Draw food
        food_x, food_y = self._food.get_position()
        pygame.draw.rect(
            screen, 
            (255, 0, 0), 
            pygame.Rect(food_x * 20, food_y * 20, 20, 20)
        )
        
        # Update display
        pygame.display.flip()