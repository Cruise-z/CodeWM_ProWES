"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Optional, Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the game lifecycle.
    
    This class manages the game state, handles user input, updates game objects,
    and determines game over conditions.
    """
    
    def __init__(self, width: int = 20, height: int = 20, cell_size: int = 20):
        """
        Initialize the game with specified dimensions and cell size.
        
        Args:
            width: Width of the game grid in cells
            height: Height of the game grid in cells
            cell_size: Size of each cell in pixels
        """
        self._width = width
        self._height = height
        self._cell_size = cell_size
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(width, height)
        self._collision = Collision()
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode(
            (width * cell_size, height * cell_size)
        )
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
    
    def _handle_input(self) -> None:
        """
        Handle keyboard input for snake direction changes.
        
        Processes pygame events to detect arrow key presses and change
        the snake's direction accordingly.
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
        Update game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        if self._collision.check_snake_food_collision(self._snake, self._food):
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
        
        # Check for game over conditions
        if self._collision.check_game_over(self._snake, self._width, self._height):
            self._game_over = True
    
    def _draw(self) -> None:
        """
        Draw all game elements to the screen.
        
        Renders the snake, food, and score display on the pygame surface.
        """
        # Fill screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.body:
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
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Controls the game execution flow including input handling, updating,
        rendering, and game state management.
        
        Returns:
            Optional[str]: Game result status or None if unsuccessful.
        """
        running = True
        
        while running and not self._game_over:
            self._handle_input()
            self._update()
            self._draw()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
            # Check for quit event
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
        
        # Clean up pygame
        pygame.quit()
        
        if self._game_over:
            return f"Game Over! Final Score: {self._score}"
        else:
            return "Game exited normally"
    
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        
        Resets the snake, food, score, and game over status.
        """
        self._snake.reset()
        self._food.reset(self._width, self._height)
        self._score = 0
        self._game_over = False