"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle, handling game states,
event processing, and coordinating between different game components.
"""

import pygame
from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game.
    
    This class manages the game loop, event handling, rendering,
    and coordination between snake, food, and collision detection.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 grid_size: int = 20, initial_speed: int = 10):
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
            grid_size: Size of grid cells (default: 20)
            initial_speed: Initial game speed (default: 10)
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._grid_size = grid_size
        self._initial_speed = initial_speed
        
        # Initialize game components
        self._snake = Snake((screen_width // 2, screen_height // 2))
        self._food = Food(screen_width, screen_height, grid_size)
        self._collision = Collision(screen_width, screen_height, grid_size)
        
        # Game state variables
        self._score = 0
        self._game_over = False
        self._paused = False
        self._speed = initial_speed
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the display, and runs the game loop
        until the game ends.
        
        Returns:
            str: Game status message
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        screen = pygame.display.set_mode((self._screen_width, self._screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for frame rate control
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        running = False
                    elif event.key == pygame.K_SPACE:
                        self._paused = not self._paused
                    else:
                        self._handle_keydown(event.key)
            
            # Update game state if not paused
            if not self._paused:
                self._update_game_state()
            
            # Render the game
            self._render(screen)
            
            # Control game speed
            clock.tick(self._speed)
        
        # Clean up pygame
        pygame.quit()
        
        return f"Game Over! Final Score: {self._score}"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for controlling the snake.
        
        Args:
            key: The pressed key code
        """
        # Get current direction to avoid 180-degree turns
        current_direction = self._snake._direction
        
        # Define direction changes based on key presses
        direction_changes = {
            pygame.K_UP: (0, -self._grid_size),
            pygame.K_DOWN: (0, self._grid_size),
            pygame.K_LEFT: (-self._grid_size, 0),
            pygame.K_RIGHT: (self._grid_size, 0)
        }
        
        # Apply new direction if valid (not opposite to current direction)
        if key in direction_changes:
            new_direction = direction_changes[key]
            # Prevent 180-degree turns
            if (new_direction[0] != -current_direction[0] or 
                new_direction[1] != -current_direction[1]):
                self._snake.change_direction(new_direction)
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collisions = self._collision.check_collisions(self._snake, self._food)
        
        # Process collisions
        for collision_type in collisions:
            if collision_type == 'boundary' or collision_type == 'self':
                self._game_over = True
            elif collision_type == 'food':
                # Increase score
                self._score += 10
                
                # Grow the snake
                self._snake.grow()
                
                # Regenerate food
                self._food.regenerate_food(self._snake.get_body())
                
                # Increase speed slightly
                self._speed = min(self._speed + 1, 20)
    
    def _render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: Pygame surface to render on
        """
        # Fill screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.get_body():
            pygame.draw.rect(
                screen, 
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._grid_size, self._grid_size)
            )
        
        # Draw food
        food_pos = self._food.get_position()
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self._grid_size, self._grid_size)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw pause indicator
        if self._paused:
            pause_text = font.render("PAUSED", True, (255, 255, 255))
            screen.blit(pause_text, (self._screen_width // 2 - 50, 10))
        
        # Update display
        pygame.display.flip()