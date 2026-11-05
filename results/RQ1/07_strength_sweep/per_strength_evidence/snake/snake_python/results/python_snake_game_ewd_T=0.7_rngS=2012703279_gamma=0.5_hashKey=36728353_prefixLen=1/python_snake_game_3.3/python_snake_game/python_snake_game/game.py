"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle and orchestrates
the interaction between the snake, food, and collision detection.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the game lifecycle.
    
    This class manages the game state, handles user input,
    updates game objects, and renders the game display.
    """

    def __init__(self, screen_size: Tuple[int, int] = (400, 400)) -> None:
        """
        Initialize the game with a given screen size.
        
        Args:
            screen_size: The width and height of the game window in pixels
        """
        self._screen_width, self._screen_height = screen_size
        self._grid_size = (self._screen_width // 20, self._screen_height // 20)
        self._segment_size = 20
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(self._grid_size, self._segment_size)
        self._collision = Collision(self._grid_size, self._segment_size)
        
        # Game state
        self._running = True
        self._score = 0
        
        # Initialize pygame display
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode(screen_size)
        self._clock = pygame.time.Clock()
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method handles event processing, updating game state,
        and rendering the game display until the game is exited.
        """
        while self._running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for changing snake direction.
        
        Args:
            key: The pygame key constant pressed
        """
        if key == pygame.K_UP:
            self._snake.change_direction((0, -1))
        elif key == pygame.K_DOWN:
            self._snake.change_direction((0, 1))
        elif key == pygame.K_LEFT:
            self._snake.change_direction((-1, 0))
        elif key == pygame.K_RIGHT:
            self._snake.change_direction((1, 0))
            
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the snake, checking for collisions,
        and handling food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        snake_head = self._snake.get_head_position()
        food_position = self._food.get_position()
        
        if self._collision.check_food_collision(snake_head, food_position):
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
            
        # Check for boundary collision
        if self._collision.check_boundary_collision(snake_head):
            self._running = False
            
        # Check for self collision
        if self._collision.check_self_collision(self._snake.get_segments()):
            self._running = False
            
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill the screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.get_segments():
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),
                pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
            )
            
        # Draw the food
        food_surface = self._food.get_surface()
        self._screen.blit(food_surface, self._food.get_position())
        
        # Update the display
        pygame.display.flip()