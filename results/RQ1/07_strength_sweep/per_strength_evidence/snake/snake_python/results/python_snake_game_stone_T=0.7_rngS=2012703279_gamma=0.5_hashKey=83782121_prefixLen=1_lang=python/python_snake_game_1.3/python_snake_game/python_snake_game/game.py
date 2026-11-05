"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Main game class that orchestrates the game lifecycle."""
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20, fps: int = 10) -> None:
        """
        Initialize the Game with its parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment in pixels
            fps: Frames per second for the game loop
        """
        # Game settings
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = segment_size
        self._fps = fps
        
        # Game objects
        self._snake = Snake(segment_size=segment_size)
        self._food = Food(segment_size=segment_size, 
                         screen_width=screen_width, 
                         screen_height=screen_height)
        self._collision = Collision(segment_size=segment_size)
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Pygame setup
        pygame.init()
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
    
    def _handle_events(self) -> None:
        """
        Handle Pygame events including user input for direction changes.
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
        Update the game state including snake movement and collision checks.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        if self._collision.check_collision(self._snake.segments, self._food.position):
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
            
        # Check for self collision
        if self._collision.check_self_collision(self._snake.segments):
            self._game_over = True
    
    def _draw_game(self) -> None:
        """
        Draw the current game state to the screen.
        """
        # Fill the screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.segments:
            pygame.draw.rect(self._screen, (0, 255, 0),
                           pygame.Rect(segment[0], segment[1],
                                     self._segment_size, self._segment_size))
        
        # Draw the food
        pygame.draw.rect(self._screen, (255, 0, 0),
                       pygame.Rect(self._food.position[0], self._food.position[1],
                                 self._segment_size, self._segment_size))
        
        # Update the display
        pygame.display.flip()
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("Game Over" or "Quit")
        """
        running = True
        while running and not self._game_over:
            self._handle_events()
            self._update_game_state()
            self._draw_game()
            self._clock.tick(self._fps)
            
            # Check for quit event
            if pygame.event.peek(pygame.QUIT):
                running = False
                
        pygame.quit()
        return "Game Over" if self._game_over else "Quit"