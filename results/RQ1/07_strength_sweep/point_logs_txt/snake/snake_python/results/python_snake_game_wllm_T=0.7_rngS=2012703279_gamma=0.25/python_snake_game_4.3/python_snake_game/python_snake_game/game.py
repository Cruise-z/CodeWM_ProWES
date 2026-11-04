"""
Game orchestration module for the Python Snake Game.

This module manages the overall game lifecycle, including initializing
game components, running the main game loop, and handling game states.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the game state and manages game components.
    
    This class handles the game loop, user input, updating game state,
    and rendering the game.
    """

    def __init__(self, screen_size: Tuple[int, int] = (400, 400), 
                 grid_size: Tuple[int, int] = (20, 20), 
                 cell_size: int = 20):
        """
        Initialize the game with screen and grid parameters.
        
        Args:
            screen_size: The dimensions of the game window (width, height)
            grid_size: The dimensions of the game grid (width, height)
            cell_size: The size of each cell in pixels
        """
        self._screen_size = screen_size
        self._grid_size = grid_size
        self._cell_size = cell_size
        
        # Initialize game components
        self._snake = Snake()
        self._food = Food(grid_size, cell_size)
        self._collision = Collision(grid_size, cell_size)
        
        # Game state
        self._running = False
        self._game_over = False
        
        # Setup pygame
        pygame.display.set_mode(screen_size)
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method handles event processing, updating game state,
        checking collisions, and rendering the game.
        """
        self._running = True
        
        while self._running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state if not game over
            if not self._game_over:
                self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
        
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for controlling the snake.
        
        Args:
            key: The pygame key code pressed
        """
        if key == pygame.K_UP:
            self._snake.change_direction((0, -1))
        elif key == pygame.K_DOWN:
            self._snake.change_direction((0, 1))
        elif key == pygame.K_LEFT:
            self._snake.change_direction((-1, 0))
        elif key == pygame.K_RIGHT:
            self._snake.change_direction((1, 0))
        elif key == pygame.K_r and self._game_over:
            # Restart game if R key is pressed and game is over
            self._restart_game()
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the snake, checking collisions, and 
        handling food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check if snake ate food
        if self._collision.check_collision(self._snake, self._food):
            self._snake.grow()
            self._food.generate_food()
        
        # Check for collisions
        if (self._collision.check_wall_collision(self._snake) or 
            self._collision.check_self_collision(self._snake)):
            self._game_over = True
    
    def _render(self) -> None:
        """
        Render the game state to the screen.
        
        This includes drawing the snake, food, and game over message.
        """
        # Fill the screen with black
        pygame.display.get_surface().fill((0, 0, 0))
        
        # Draw food
        food_pos = self._food.position
        food_rect = pygame.Rect(
            food_pos[0] * self._cell_size,
            food_pos[1] * self._cell_size,
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(pygame.display.get_surface(), (255, 0, 0), food_rect)
        
        # Draw snake
        for segment in self._snake.segments:
            segment_rect = pygame.Rect(
                segment[0] * self._cell_size,
                segment[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(pygame.display.get_surface(), (0, 255, 0), segment_rect)
        
        # Draw game over message if needed
        if self._game_over:
            font = pygame.font.Font(None, 36)
            text = font.render("Game Over! Press R to restart", True, (255, 255, 255))
            text_rect = text.get_rect(center=(self._screen_size[0]//2, self._screen_size[1]//2))
            pygame.display.get_surface().blit(text, text_rect)
        
        # Update display
        pygame.display.flip()
    
    def _restart_game(self) -> None:
        """
        Restart the game by resetting all game state.
        """
        self._snake = Snake()
        self._food = Food(self._grid_size, self._cell_size)
        self._game_over = False