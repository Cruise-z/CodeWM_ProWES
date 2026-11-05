"""
Game orchestration module for the Python Snake Game.

This module manages the overall game lifecycle, including initializing
game components, running the main game loop, and handling game states.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the game lifecycle and manages game state.
    
    This class handles the main game loop, input processing, updating game
    state, and rendering the game.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20), 
                 cell_size: int = 20, screen_size: Tuple[int, int] = (400, 400)):
        """
        Initialize the game with specified parameters.
        
        Args:
            grid_size: Dimensions of the game grid as (width, height)
            cell_size: Size of each grid cell in pixels
            screen_size: Dimensions of the game window as (width, height)
        """
        self._grid_size = grid_size
        self._cell_size = cell_size
        self._screen_size = screen_size
        
        # Initialize game components
        self._snake = Snake()
        self._food = Food(grid_size)
        self._collision = Collision()
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Pygame setup
        pygame.display.set_mode(screen_size)
        self._screen = pygame.display.get_surface()
        self._clock = pygame.time.Clock()
        
        # Font for score display
        self._font = pygame.font.Font(None, 36)

    @property
    def grid_size(self) -> Tuple[int, int]:
        """
        Get the game grid size.
        
        Returns:
            Grid dimensions as (width, height)
        """
        return self._grid_size

    @property
    def cell_size(self) -> int:
        """
        Get the size of each grid cell.
        
        Returns:
            Cell size in pixels
        """
        return self._cell_size

    @property
    def screen_size(self) -> Tuple[int, int]:
        """
        Get the game screen size.
        
        Returns:
            Screen dimensions as (width, height)
        """
        return self._screen_size

    def _handle_input(self) -> None:
        """
        Process player input for controlling the snake.
        
        Handles keyboard events for changing snake direction.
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

    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if (self._collision.check_wall_collision(self._snake, self._grid_size) or
            self._collision.check_self_collision(self._snake)):
            self._game_over = True
            return
            
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            self._snake.grow()
            self._food.generate_food()
            self._score += 1

    def _draw(self) -> None:
        """
        Draw the current game state to the screen.
        
        Renders the snake, food, and score.
        """
        # Fill the screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            rect = pygame.Rect(
                segment[0] * self._cell_size,
                segment[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(self._screen, (0, 255, 0), rect)
            
        # Draw food
        food_rect = pygame.Rect(
            self._food.position[0] * self._cell_size,
            self._food.position[1] * self._cell_size,
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(self._screen, (255, 0, 0), food_rect)
        
        # Draw score
        score_text = self._font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()

    def run_game(self) -> None:
        """
        Run the main game loop.
        
        Continues until the game is over, processing input, updating state,
        and rendering the game.
        """
        running = True
        while running and not self._game_over:
            self._handle_input()
            self._update()
            self._draw()
            self._clock.tick(10)  # Control game speed
            
        # Display game over message
        if self._game_over:
            game_over_text = self._font.render("Game Over! Press Q to quit.", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._screen_size[0]//2, self._screen_size[1]//2))
            self._screen.blit(game_over_text, text_rect)
            pygame.display.flip()
            
            # Wait for user to quit
            waiting = True
            while waiting:
                for event in pygame.event.get():
                    if event.type == pygame.QUIT:
                        waiting = False
                    elif event.type == pygame.KEYDOWN:
                        if event.key == pygame.K_q:
                            waiting = False
                            
        # Clean up
        pygame.quit()