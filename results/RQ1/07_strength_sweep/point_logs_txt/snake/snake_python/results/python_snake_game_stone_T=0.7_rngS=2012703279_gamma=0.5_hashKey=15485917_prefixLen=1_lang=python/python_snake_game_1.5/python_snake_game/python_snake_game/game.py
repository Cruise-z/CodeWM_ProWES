"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game logic.
    
    This class manages the game loop, handles user input, updates
    game state, and renders the game components.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 initial_snake_position: Tuple[int, int] = (400, 300)) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            initial_snake_position: The starting position of the snake (x, y)
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._screen = None
        self._clock = None
        
        # Initialize game components
        self._snake = Snake(initial_snake_position)
        self._food = Food()
        self._food.generate_food((screen_width, screen_height), self._snake.segments)
        
        # Game state
        self._game_over = False
        self._score = 0

    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score
        """
        return self._score

    def _handle_events(self) -> None:
        """
        Handle pygame events including user input.
        
        Processes keyboard input to control the snake's direction.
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
        Update the game state.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if Collision.check_collision(self._snake, self._food, 
                                   (self._screen_width, self._screen_height)):
            self._game_over = True
            return
            
        # Check if snake ate food
        if Collision.check_snake_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            
            # Increase score
            self._score += 10
            
            # Generate new food
            self._food.generate_food((self._screen_width, self._screen_height), 
                                   self._snake.segments)

    def _draw(self) -> None:
        """
        Draw all game elements on the screen.
        
        Renders the snake and food on the game surface.
        """
        if self._screen is None:
            return
            
        # Fill screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(self._screen, (0, 255, 0), 
                           pygame.Rect(segment[0], segment[1], 
                                     self._snake._segment_size, self._snake._segment_size))
        
        # Draw food
        pygame.draw.rect(self._screen, (255, 0, 0), 
                       pygame.Rect(self._food.position[0], self._food.position[1], 
                                 self._food._segment_size, self._food._segment_size))
        
        # Update display
        pygame.display.flip()

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Initializes the pygame environment and manages the game execution
        cycle until the game ends.
        
        Returns:
            A string indicating the game result ("game_over" or "quit")
        """
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode((self._screen_width, self._screen_height))
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
        # Game loop
        running = True
        while running and not self._game_over:
            # Handle events
            self._handle_events()
            
            # Update game state
            self._update()
            
            # Draw everything
            self._draw()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
            # Check for quit event
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
        
        # Clean up
        pygame.quit()
        
        if self._game_over:
            return "game_over"
        else:
            return "quit"