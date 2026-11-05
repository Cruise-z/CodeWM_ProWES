"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle, handling the game loop,
input processing, rendering, and state management.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game lifecycle.
    
    This class manages the game state, processes user input, updates game
    objects, and handles rendering.
    """

    def __init__(self, screen_size: Tuple[int, int] = (800, 600)) -> None:
        """
        Initialize the game with specified screen dimensions.
        
        Args:
            screen_size: The (width, height) of the game window in pixels
        """
        self._screen_size = screen_size
        self._grid_size = (screen_size[0] // 20, screen_size[1] // 20)
        self._snake = Snake((self._grid_size[0] // 2 * 20, self._grid_size[1] // 2 * 20))
        self._food = Food(self._grid_size)
        self._boundaries = screen_size
        self._score = 0
        self._game_over = False
        self._clock = pygame.time.Clock()
        self._screen = pygame.display.set_mode(screen_size)
        pygame.display.set_caption("Python Snake Game")

    def _handle_input(self) -> None:
        """
        Process user input for controlling the snake.
        
        Handles keyboard events to change snake direction.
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
        Update the game state for one frame.
        
        This includes moving the snake, checking for collisions,
        and handling food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if Collision.check_collision(self._snake, self._food, self._boundaries):
            self._game_over = True
            return
            
        # Check if snake ate food
        if Collision.check_snake_food_collision(self._snake, self._food):
            self._snake.grow()
            self._score += 1
            self._food.generate_food(self._snake.segments)

    def _render(self) -> None:
        """
        Render all game elements to the screen.
        
        Draws the snake, food, and score display.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw food
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),
            pygame.Rect(self._food.position[0], self._food.position[1], 20, 20)
        )
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),
                pygame.Rect(segment[0], segment[1], 20, 20)
            )
            
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()

    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution flow, handling input,
        updating state, and rendering until the game is over.
        """
        while not self._game_over:
            self._handle_input()
            self._update_game_state()
            self._render()
            self._clock.tick(10)  # Control game speed
            
        # Show game over message
        font = pygame.font.Font(None, 72)
        game_over_text = font.render("GAME OVER", True, (255, 255, 255))
        text_rect = game_over_text.get_rect(center=(self._screen_size[0]//2, self._screen_size[1]//2))
        self._screen.blit(game_over_text, text_rect)
        pygame.display.flip()
        
        # Wait a bit before quitting
        pygame.time.wait(2000)