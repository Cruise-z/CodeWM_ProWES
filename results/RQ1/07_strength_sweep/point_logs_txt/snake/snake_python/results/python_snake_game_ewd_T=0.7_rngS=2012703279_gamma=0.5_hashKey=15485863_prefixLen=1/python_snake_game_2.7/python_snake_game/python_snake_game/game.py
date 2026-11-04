"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Manages the overall game state and execution flow.
    
    This class orchestrates the game components, handles user input,
    updates game state, and renders the game display.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 initial_snake_position: Tuple[int, int] = (400, 300)) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            initial_snake_position: Initial position of the snake (x, y)
        """
        # Game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize pygame
        pygame.init()
        
        # Create game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Create game objects
        self.snake = Snake(initial_snake_position)
        self.food = Food(screen_width, screen_height)
        
        # Game state
        self.clock = pygame.time.Clock()
        self.running = False
        self.score = 0
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string describing the outcome of the game ('quit' or 'game_over')
        """
        self.running = True
        
        # Main game loop
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    return "quit"
                elif event.type == pygame.KEYDOWN:
                    # Handle keyboard input for snake direction
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((1, 0))
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
        return "game_over"
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision detection,
        and food consumption logic.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        if (Collision.check_wall_collision(self.snake, self.screen_width, self.screen_height) or
            Collision.check_self_collision(self.snake)):
            self.running = False
            return
            
        # Check if snake ate food
        if Collision.check_food_collision(self.snake, self.food):
            # Grow the snake
            self.snake.grow()
            
            # Generate new food
            self.food.generate_food()
            
            # Increase score
            self.score += 1
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        
        This method clears the screen and draws all game elements.
        """
        # Clear screen
        self.screen.fill((0, 0, 0))  # Black background
        
        # Draw food
        pygame.draw.rect(self.screen, (255, 0, 0), self.food.get_rect())
        
        # Draw snake
        for segment in self.snake.segments:
            segment_rect = pygame.Rect(segment[0], segment[1], 
                                     self.snake.segment_size, self.snake.segment_size)
            pygame.draw.rect(self.screen, (0, 255, 0), segment_rect)
        
        # Update display
        pygame.display.flip()