"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """Orchestrates the main game loop and manages game state."""
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with its properties.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The size of each snake segment in pixels
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = segment_size
        
        # Initialize game objects
        self._snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            initial_direction=(1, 0),
            segment_size=segment_size
        )
        self._food = Food(segment_size, screen_width, screen_height)
        
        # Initialize Pygame display
        pygame.display.set_mode((screen_width, screen_height))
        
    @property
    def snake(self) -> Snake:
        """
        Get the snake object.
        
        Returns:
            The Snake object
        """
        return self._snake
    
    @property
    def food(self) -> Food:
        """
        Get the food object.
        
        Returns:
            The Food object
        """
        return self._food
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ('win', 'lose', or 'quit')
        """
        # Initialize Pygame clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Game loop variables
        running = True
        game_over = False
        
        # Main game loop
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle keyboard input for direction changes
                    if not game_over:
                        if event.key == pygame.K_UP:
                            self._snake.change_direction((0, -1))
                        elif event.key == pygame.K_DOWN:
                            self._snake.change_direction((0, 1))
                        elif event.key == pygame.K_LEFT:
                            self._snake.change_direction((-1, 0))
                        elif event.key == pygame.K_RIGHT:
                            self._snake.change_direction((1, 0))
                    else:
                        # Restart game on spacebar after game over
                        if event.key == pygame.K_SPACE:
                            self._restart_game()
            
            if not game_over:
                # Update game state
                self._update_game_state()
                
                # Check for collisions
                if Collision.check_wall_collision(self._snake, self._screen_width, self._screen_height):
                    game_over = True
                elif Collision.check_self_collision(self._snake):
                    game_over = True
                elif Collision.check_collision(self._snake, self._food):
                    # Snake ate food
                    self._snake.grow()
                    self._food.generate_food()
            
            # Draw everything
            self._draw_game()
            
            # Control game speed
            clock.tick(10)  # 10 FPS
            
            # Check if game was quit
            if not running:
                return "quit"
        
        # Return game result
        if game_over:
            return "lose"
        return "win"
    
    def _update_game_state(self) -> None:
        """
        Update the game state by moving the snake.
        """
        self._snake.move()
    
    def _draw_game(self) -> None:
        """
        Draw the current game state on the screen.
        """
        # Fill screen with black
        pygame.display.get_surface().fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                pygame.display.get_surface(),
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
            )
        
        # Draw food
        pygame.draw.rect(
            pygame.display.get_surface(),
            (255, 0, 0),  # Red color
            pygame.Rect(self._food.position[0], self._food.position[1], 
                       self._segment_size, self._segment_size)
        )
        
        # Update display
        pygame.display.flip()
    
    def _restart_game(self) -> None:
        """
        Restart the game by resetting the snake and generating new food.
        """
        # Reset snake to initial state
        self._snake = Snake(
            initial_position=(self._screen_width // 2, self._screen_height // 2),
            initial_direction=(1, 0),
            segment_size=self._segment_size
        )
        
        # Generate new food
        self._food.generate_food()