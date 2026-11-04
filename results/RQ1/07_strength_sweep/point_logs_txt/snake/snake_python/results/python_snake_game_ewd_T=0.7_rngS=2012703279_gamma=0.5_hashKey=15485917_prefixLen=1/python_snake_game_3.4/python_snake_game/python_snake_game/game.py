"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
various components of the snake game including the snake, food,
and collision detection.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game loop and manages game state."""
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 grid_size: int = 20, initial_snake_length: int = 3) -> None:
        """
        Initialize the Game with screen dimensions and settings.
        
        Args:
            screen_width: The width of the game screen (default: 800)
            screen_height: The height of the game screen (default: 600)
            grid_size: The size of the grid cells (default: 20)
            initial_snake_length: The initial length of the snake (default: 3)
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._grid_size = grid_size
        self._initial_snake_length = initial_snake_length
        
        # Initialize pygame display
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Initialize game objects
        self._snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            initial_length=initial_snake_length
        )
        self._food = Food(screen_width, screen_height, grid_size)
        
        # Game state
        self._game_over = False
        self._score = 0
        self._clock = pygame.time.Clock()
        
        # Font for score display
        self._font = pygame.font.Font(None, 36)
    
    def _handle_events(self) -> None:
        """
        Handle pygame events including keyboard input for direction changes.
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
        Update the game state including snake movement and collision detection.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if (Collision.check_collision_with_walls(self._snake, self._screen_width, 
                                                self._screen_height, self._grid_size) or
            Collision.check_collision_with_self(self._snake)):
            self._game_over = True
            return
        
        # Check if snake ate food
        if Collision.check_collision_with_food(self._snake, self._food):
            self._snake.grow()
            self._food.generate_food()
            self._score += 10
    
    def _draw_game_elements(self) -> None:
        """
        Draw all game elements including snake, food, and score.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.body:
            pygame.draw.rect(
                self._screen, 
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._grid_size, self._grid_size)
            )
        
        # Draw food
        pygame.draw.rect(
            self._screen, 
            (255, 0, 0),  # Red color
            pygame.Rect(self._food.position[0], self._food.position[1], 
                       self._grid_size, self._grid_size)
        )
        
        # Draw score
        score_text = self._font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_text = self._font.render("Game Over! Press Q to quit.", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._screen_width//2, self._screen_height//2))
            self._screen.blit(game_over_text, text_rect)
        
        # Update display
        pygame.display.flip()
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game status ("running" or "game_over")
        """
        running = True
        
        while running:
            self._handle_events()
            
            if self._game_over:
                # Wait for player to press 'Q' to quit
                for event in pygame.event.get():
                    if event.type == pygame.KEYDOWN:
                        if event.key == pygame.K_q:
                            running = False
                continue
            
            self._update_game_state()
            self._draw_game_elements()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
        
        return "game_over" if self._game_over else "running"