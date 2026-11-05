"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, event processing,
and coordination between game components.
"""

import pygame
from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game.
    
    This class manages the game state, handles user input,
    updates game objects, and renders the game screen.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_width: int = 40, grid_height: int = 30,
                 segment_size: int = 20) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
        """
        # Screen setup
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Game grid setup
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
        
        # Game objects
        self._snake = Snake(
            initial_position=[(100, 100), (80, 100), (60, 100)],
            segment_size=segment_size
        )
        self._food = Food(grid_width, grid_height, segment_size)
        
        # Game state
        self._running = True
        self._clock = pygame.time.Clock()
        self._score = 0
        
        # Colors
        self._black = (0, 0, 0)
        self._white = (255, 255, 255)
        self._green = (0, 255, 0)
        self._red = (255, 0, 0)
    
    def _handle_events(self) -> None:
        """
        Handle pygame events including keyboard input and window closing.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._running = False
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self._snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction((1, 0))
    
    def _update(self) -> None:
        """
        Update game state including snake movement and collision detection.
        """
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        if Collision.check_collision(self._snake.head, self._food.rect):
            self._snake.grow()
            self._food.generate_food()
            self._score += 10
        
        # Check for self collision
        if Collision.check_self_collision(self._snake.segments):
            self._running = False
    
    def _draw(self) -> None:
        """
        Draw all game elements to the screen.
        """
        # Clear screen
        self._screen.fill(self._black)
        
        # Draw snake
        for segment_rect in self._snake.get_body_rects():
            pygame.draw.rect(self._screen, self._green, segment_rect)
        
        # Draw food
        pygame.draw.rect(self._screen, self._red, self._food.rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, self._white)
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            String indicating the game result ("quit" or "game_over")
        """
        while self._running:
            self._handle_events()
            self._update()
            self._draw()
            self._clock.tick(10)  # Control game speed
        
        return "game_over"