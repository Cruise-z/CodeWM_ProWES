"""
Automated test suite for the Flappy Bird game implementation.
Tests cover core game mechanics including initialization, physics,
movement, collision detection, scoring, and state management.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_bird_initialization():
    """Test Bird initialization and basic properties."""
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird.x == 100
    assert bird.y == 300
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_vy = bird.vy
    bird.flap()
    assert bird.vy == initial_vy - bird.flap_impulse


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_vy = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_vy + gravity


def test_bird_update_position():
    """Test Bird position update after gravity and flap."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_y = bird.y
    initial_vy = bird.vy
    
    # Apply gravity
    bird.apply_gravity(0.5)
    assert bird.vy == initial_vy + 0.5
    
    # Update position
    bird.update_position()
    assert bird.y == initial_y + bird.vy


def test_bird_bounds():
    """Test Bird bounds calculation."""
    bird = Bird(x=100, y=300, width=30, height=20)
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    
    bird.reset(x=200, y=400)
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    initial_x = pipe.x
    dx = 2.0
    pipe.move(dx)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 200 - 150 / 2
    assert gap_bottom == 200 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body regions calculation."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    # Upper pipe region
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0    # top
    assert upper_rect[2] == 350  # right
    assert upper_rect[3] == 125  # bottom (gap_y - gap_size/2)
    # Lower pipe region
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 375  # top (gap_y + gap_size/2)
    assert lower_rect[2] == 350  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    from flappy_bird_game.collision import rects_intersect
    
    # Non-intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (15, 15, 25, 25)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Touching rectangles (should not intersect)
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert rects_intersect(rect_a, rect_b) is False


def test_collision_bird_hits_boundary():
    """Test Bird boundary collision detection."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    # Bird within boundaries
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, world_height=600) is False
    
    # Bird hitting top boundary
    bird.y = 0
    assert bird_hits_boundary(bird, world_height=600) is True
    
    # Bird hitting bottom boundary
    bird.y = 600
    assert bird_hits_boundary(bird, world_height=600) is True


def test_collision_bird_hits_pipe_upper():
    """Test Bird collision with upper pipe region."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    bird = Bird(x=320, y=100, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, world_height=600) is True


def test_collision_bird_hits_pipe_lower():
    """Test Bird collision with lower pipe region."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    bird = Bird(x=320, y=500, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, world_height=600) is True


def test_game_initialization():
    """Test Game initialization."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is True


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_without_collision():
    """Test Game step without collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    initial_score = game.score
    initial_bird_y = game.bird.y
    
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > initial_bird_y
    assert game.score == initial_score


def test_game_flap():
    """Test Game flap functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    initial_vy = game.bird.vy
    game.flap()
    assert game.bird.vy == initial_vy - game.bird.flap_impulse


def test_game_bird_collision_with_boundary():
    """Test Game collision with boundary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.bird.y = 0  # Move bird to top boundary
    game.step()
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_bird_collision_with_pipe():
    """Test Game collision with pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    game.bird.x = 120
    game.bird.y = 180
    game.step()
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test Game scoring mechanism."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    game.bird.x = 150  # Bird passes the pipe
    game.step()
    assert game.score == 1


def test_game_reset():
    """Test Game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    game.bird.x = 150
    game.step()
    game.reset()
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0.0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'


def test_game_get_state():
    """Test Game get_state method."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    state = game.get_state()
    assert state['bird']['x'] == 100
    assert state['bird']['y'] == 300
    assert state['bird']['vy'] == 0.0
    assert state['score'] == 0
    assert state['state'] == 'running'
    assert state['pipes'] == []


def test_game_completion_when_no_pipes():
    """Test Game completion when no pipes are present and end_when_no_pipes is True."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.end_when_no_pipes = True
    game.step()
    assert game.state == 'completed'


def test_game_deterministic_behavior():
    """Test that game behaves deterministically across steps."""
    game1 = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game2 = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add same pipes to both games
    game1.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game2.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Run same sequence of actions on both games
    for _ in range(5):
        game1.flap()
        game2.flap()
        game1.step()
        game2.step()
        
        # Compare states
        state1 = game1.get_state()
        state2 = game2.get_state()
        assert state1['bird']['x'] == state2['bird']['x']
        assert state1['bird']['y'] == state2['bird']['y']
        assert state1['bird']['vy'] == state2['bird']['vy']
        assert state1['score'] == state2['score']
        assert state1['state'] == state2['state']