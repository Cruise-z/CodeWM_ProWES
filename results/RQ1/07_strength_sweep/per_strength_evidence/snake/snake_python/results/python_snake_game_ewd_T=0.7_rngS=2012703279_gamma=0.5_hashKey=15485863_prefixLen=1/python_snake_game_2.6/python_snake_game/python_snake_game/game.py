"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Manages the overall game state and execution flow.
    
    This class coordinates the snake movement, food generation,
    collision detection, and game loop control.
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
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game objects
        self.snake = Snake(initial_snake_position)
        self.food = Food(screen_width, screen_height)
        self.collision = Collision()
        
        # Game state
        self.score = 0
        self.game_over = False
        self.clock = pygame.time.Clock()
        
    def handle_input(self) -> None:
        """
        Handle user input for controlling the snake.
        
        Processes keyboard events to change snake direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))
                    
    def update(self) -> None:
        """
        Update game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        if (Collision.check_wall_collision(self.snake, self.screen_width, self.screen_height) or
            Collision.check_self_collision(self.snake)):
            self.game_over = True
            return
            
        # Check if snake ate food
        if Collision.check_food_collision(self.snake, self.food):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 1
            
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame display, handles input, updates game state,
        and renders the game until game over condition is met.
        """
        # Initialize pygame display
        pygame.display.set_caption("Python Snake Game")
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        
        # Main game loop
        while not self.game_over:
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Render everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw snake
            for segment in self.snake.segments:
                pygame.draw.rect(screen, (0, 255, 0), 
                               pygame.Rect(segment[0], segment[1], 
                                         self.snake.segment_size, self.snake.segment_size))
            
            # Draw food
            pygame.draw.rect(screen, (255, 0, 0), self.food.get_rect())
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
        # Display final score
        font = pygame.font.Font(None, 36)
        text = font.render(f"Game Over! Score: {self.score}", True, (255, 255, 255))
        screen.blit(text, (self.screen_width//2 - 100, self.screen_height//2))
        pygame.display.flip()
        
        # Wait for a moment before quitting
        pygame.time.wait(2000)